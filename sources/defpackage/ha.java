package defpackage;

import java.util.Arrays;
public final class ha {
    public static final ha c = new ha(new fa[0]);
    public static final fa d;
    public static final String e;
    public final int a;
    public final fa[] b;

    static {
        fa faVar = new fa(-1, new int[0], new g57[0], new long[0], new String[0], new ga[0]);
        int[] iArr = faVar.d;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = faVar.e;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, -9223372036854775807L);
        g57[] g57VarArr = (g57[]) Arrays.copyOf(faVar.c, 0);
        String[] strArr = (String[]) Arrays.copyOf(faVar.f, 0);
        ga[] gaVarArr = faVar.g;
        d = new fa(0, copyOf, g57VarArr, copyOf2, strArr, (ga[]) Arrays.copyOf(gaVarArr, Math.max(0, gaVarArr.length)));
        String str = ovc.a;
        e = "1";
    }

    public ha(fa[] faVarArr) {
        this.a = faVarArr.length;
        this.b = faVarArr;
    }

    public final fa a(int i) {
        if (i < 0) {
            return d;
        }
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ha.class == obj.getClass()) {
                ha haVar = (ha) obj;
                if (this.a == haVar.a && Arrays.equals(this.b, haVar.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (((this.a * 29791) + 1) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[");
        int i = 0;
        while (true) {
            fa[] faVarArr = this.b;
            if (i < faVarArr.length) {
                sb.append("adGroup(timeUs=0, contentResumeOffsetUs=0, ads=[");
                faVarArr[i].getClass();
                faVarArr[i].getClass();
                for (int i2 = 0; i2 < faVarArr[i].d.length; i2++) {
                    sb.append("ad(state=");
                    int i3 = faVarArr[i].d[i2];
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    if (i3 != 4) {
                                        sb.append('?');
                                    } else {
                                        sb.append('!');
                                    }
                                } else {
                                    sb.append('P');
                                }
                            } else {
                                sb.append('S');
                            }
                        } else {
                            sb.append('R');
                        }
                    } else {
                        sb.append('_');
                    }
                    sb.append(", durationUs=");
                    sb.append(faVarArr[i].e[i2]);
                    sb.append(')');
                    if (i2 < faVarArr[i].d.length - 1) {
                        sb.append(", ");
                    }
                }
                sb.append("])");
                if (i < faVarArr.length - 1) {
                    sb.append(", ");
                }
                i++;
            } else {
                sb.append("])");
                return sb.toString();
            }
        }
    }
}
