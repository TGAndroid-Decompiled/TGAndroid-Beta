package defpackage;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
public abstract class khf {
    public static long[] a(RandomAccessFile randomAccessFile, long j, long j2, String str) {
        long[] c;
        int b = b(str);
        int i = 0;
        while (8 + j <= j2) {
            int i2 = i + 1;
            if (i < 4096 && (c = c(randomAccessFile, j, j2)) != null) {
                if (c[2] == b) {
                    return c;
                }
                i = i2;
                j = c[1];
            } else {
                return null;
            }
        }
        return null;
    }

    public static int b(String str) {
        return (str.charAt(0) << 24) | (str.charAt(1) << 16) | (str.charAt(2) << '\b') | str.charAt(3);
    }

    public static long[] c(RandomAccessFile randomAccessFile, long j, long j2) {
        randomAccessFile.seek(j);
        long readInt = randomAccessFile.readInt() & 4294967295L;
        int readInt2 = randomAccessFile.readInt();
        long j3 = 8 + j;
        if (readInt == 1) {
            j3 = j + 16;
            if (j3 <= j2) {
                readInt = randomAccessFile.readLong();
            } else {
                return null;
            }
        } else if (readInt == 0) {
            readInt = j2 - j;
        }
        if (readInt >= j3 - j) {
            long j4 = j + readInt;
            if (j4 <= j2) {
                return new long[]{j3, j4, readInt2};
            }
            return null;
        }
        return null;
    }

    public static long[] d(File file) {
        long[] c;
        long[] e;
        if (file != null && file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                long[] a = a(randomAccessFile, 0L, randomAccessFile.length(), "moov");
                if (a != null) {
                    long j = a[0];
                    long j2 = a[1];
                    int i = 0;
                    while (8 + j <= j2) {
                        int i2 = i + 1;
                        if (i >= 4096 || (c = c(randomAccessFile, j, j2)) == null) {
                            break;
                        } else if (c[2] == b("trak") && (e = e(randomAccessFile, c[0], c[1])) != null) {
                            randomAccessFile.close();
                            return e;
                        } else {
                            j = c[1];
                            i = i2;
                        }
                    }
                }
                randomAccessFile.close();
                return null;
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static long[] e(RandomAccessFile randomAccessFile, long j, long j2) {
        int i;
        long readInt;
        long[] a = a(randomAccessFile, j, j2, "mdia");
        if (a != null) {
            long[] a2 = a(randomAccessFile, a[0], a[1], "hdlr");
            long[] a3 = a(randomAccessFile, a[0], a[1], "mdhd");
            if (a2 != null && a3 != null) {
                long j3 = a2[1];
                long j4 = a2[0];
                if (j3 - j4 >= 12 && a3[1] - a3[0] >= 24) {
                    randomAccessFile.seek(j4 + 8);
                    if (randomAccessFile.readInt() == b("vide")) {
                        randomAccessFile.seek(a3[0]);
                        int readInt2 = randomAccessFile.readInt() >>> 24;
                        if (readInt2 != 1 || a3[1] - a3[0] >= 32) {
                            long j5 = a3[0];
                            if (readInt2 == 1) {
                                i = 20;
                            } else {
                                i = 12;
                            }
                            randomAccessFile.seek(j5 + i);
                            int readInt3 = randomAccessFile.readInt();
                            if (readInt3 > 0) {
                                if (readInt2 == 1) {
                                    readInt = randomAccessFile.readLong();
                                } else {
                                    readInt = randomAccessFile.readInt() & 4294967295L;
                                }
                                long j6 = 0;
                                if (readInt > 0 && readInt < 9223372036854775L) {
                                    j6 = (readInt * 1000) / readInt3;
                                }
                                return new long[]{readInt3, j6};
                            }
                            return null;
                        }
                        return null;
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
