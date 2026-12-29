package defpackage;

import android.hardware.DataSpace;
import android.media.metrics.EditingEndedEvent;
import android.media.metrics.EditingSession;
import android.media.metrics.MediaItemInfo;
import android.os.SystemClock;
import android.util.Size;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class oy3 {
    public static final SparseIntArray f;
    public static final SparseIntArray g;
    public static final SparseIntArray h;
    public static final SparseIntArray i;
    public final long a = SystemClock.elapsedRealtime();
    public final boolean b;
    public final boolean c;
    public final String d;
    public final ny3 e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        g = sparseIntArray2;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        h = sparseIntArray3;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        i = sparseIntArray4;
        sparseIntArray.put(1000, 1);
        sparseIntArray.put(1001, 2);
        sparseIntArray.put(2000, 3);
        sparseIntArray.put(2001, 4);
        sparseIntArray.put(2002, 5);
        sparseIntArray.put(2003, 3);
        sparseIntArray.put(2004, 6);
        sparseIntArray.put(2005, 7);
        sparseIntArray.put(2006, 8);
        sparseIntArray.put(2007, 9);
        sparseIntArray.put(2008, 10);
        sparseIntArray.put(3001, 11);
        sparseIntArray.put(3002, 12);
        sparseIntArray.put(3003, 13);
        sparseIntArray.put(4001, 14);
        sparseIntArray.put(4002, 15);
        sparseIntArray.put(4003, 16);
        sparseIntArray.put(5001, 17);
        sparseIntArray.put(6001, 18);
        sparseIntArray.put(7001, 19);
        sparseIntArray.put(7002, 2);
        sparseIntArray2.put(-1, 0);
        sparseIntArray2.put(2, 131072);
        sparseIntArray2.put(1, 65536);
        sparseIntArray2.put(6, 393216);
        sparseIntArray3.put(-1, 0);
        sparseIntArray3.put(2, 268435456);
        sparseIntArray3.put(1, 134217728);
        sparseIntArray4.put(-1, 0);
        sparseIntArray4.put(1, 4194304);
        sparseIntArray4.put(3, 12582912);
        sparseIntArray4.put(2, 8388608);
        sparseIntArray4.put(10, 16777216);
        sparseIntArray4.put(6, 29360128);
        sparseIntArray4.put(7, 33554432);
    }

    public oy3(ny3 ny3Var, String str, boolean z, boolean z2) {
        this.e = ny3Var;
        this.d = str;
        this.b = z;
        this.c = z2;
    }

    public static long b(String str) {
        long j;
        if (xn7.i(str)) {
            j = 4;
        } else {
            j = 0;
        }
        if (xn7.m(str)) {
            j |= 2;
        }
        if (xn7.k(str)) {
            return j | 1;
        }
        return j;
    }

    public static ArrayList c(gj9 gj9Var) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < gj9Var.d; i2++) {
            eb4 eb4Var = (eb4) gj9Var.get(i2);
            MediaItemInfo.Builder a = my3.a();
            a.setClipDurationMillis(lbf.n0(eb4Var.a));
            String str = eb4Var.e;
            if (str != null) {
                a.addCodecName(str);
            }
            String str2 = eb4Var.d;
            if (str2 != null) {
                a.addCodecName(str2);
            }
            et4 et4Var = eb4Var.c;
            if (et4Var != null) {
                String str3 = et4Var.t;
                String str4 = et4Var.s;
                if (str4 != null) {
                    a.setContainerMimeType(str4);
                }
                if (str3 != null) {
                    a.addSampleMimeType(str3);
                    a.addDataType(b(str3));
                }
                float f2 = et4Var.F;
                if (f2 != -1.0f) {
                    a.setVideoFrameRate(f2);
                }
                int i3 = et4Var.A;
                if (i3 == -1) {
                    i3 = -1;
                }
                int i4 = et4Var.B;
                if (i4 == -1) {
                    i4 = -1;
                }
                a.setVideoSize(new Size(i3, i4));
                xn2 xn2Var = et4Var.L;
                if (xn2Var != null) {
                    a.setVideoDataSpace(DataSpace.pack(g.get(xn2Var.a, 0), i.get(xn2Var.c, 0), h.get(xn2Var.b, 0)));
                }
            }
            et4 et4Var2 = eb4Var.b;
            if (et4Var2 != null) {
                String str5 = et4Var2.t;
                if (str5 != null) {
                    a.addSampleMimeType(str5);
                    a.addDataType(b(str5));
                }
                int i5 = et4Var2.N;
                if (i5 != -1) {
                    a.setAudioChannelCount(i5);
                }
                int i6 = et4Var2.P;
                if (i6 != -1) {
                    a.setAudioSampleRateHz(i6);
                }
            }
            arrayList.add(a.build());
        }
        return arrayList;
    }

    public static MediaItemInfo d(fb4 fb4Var) {
        MediaItemInfo.Builder a = my3.a();
        long j = fb4Var.a;
        String str = fb4Var.n;
        String str2 = fb4Var.g;
        if (j != -9223372036854775807L) {
            a.setDurationMillis(j);
        }
        if (str2 != null) {
            a.addSampleMimeType(str2);
            a.addDataType(b(str2));
        }
        if (str != null) {
            a.addSampleMimeType(str);
            a.addDataType(b(str));
        }
        int i2 = fb4Var.d;
        int i3 = -1;
        if (i2 != -1) {
            a.setAudioChannelCount(i2);
        }
        int i4 = fb4Var.e;
        if (i4 != -2147483647) {
            a.setAudioSampleRateHz(i4);
        }
        String str3 = fb4Var.f;
        if (str3 != null) {
            a.addCodecName(str3);
        }
        String str4 = fb4Var.m;
        if (str4 != null) {
            a.addCodecName(str4);
        }
        a.setVideoSampleCount(fb4Var.l);
        int i5 = fb4Var.k;
        if (i5 == -1) {
            i5 = -1;
        }
        int i6 = fb4Var.j;
        if (i6 != -1) {
            i3 = i6;
        }
        a.setVideoSize(new Size(i5, i3));
        xn2 xn2Var = fb4Var.i;
        if (xn2Var != null) {
            a.setVideoDataSpace(DataSpace.pack(g.get(xn2Var.a, 0), i.get(xn2Var.c, 0), h.get(xn2Var.b, 0)));
        }
        return a.build();
    }

    public final EditingEndedEvent.Builder a(int i2) {
        EditingEndedEvent.Builder exporterName = new EditingEndedEvent.Builder(i2).setTimeSinceCreatedMillis(SystemClock.elapsedRealtime() - this.a).setExporterName("androidx.media3:media3-transformer:1.11.1");
        String str = this.d;
        if (str != null) {
            exporterName.setMuxerName(str);
        }
        return exporterName;
    }

    public final void e(int i2) {
        EditingSession editingSession;
        EditingEndedEvent.Builder a = a(2);
        if (i2 != -1) {
            a.setFinalProgressPercent(i2);
        }
        if (this.b) {
            a.addOperationType(8L);
        }
        if (this.c) {
            a.addOperationType(4L);
        }
        EditingEndedEvent build = a.build();
        ny3 ny3Var = this.e;
        if (!ny3Var.b && (editingSession = ny3Var.a) != null) {
            editingSession.reportEditingEndedEvent(build);
            ny3Var.b = true;
        }
        try {
            eu2.s(ny3Var);
        } catch (Exception e) {
            tgg.e("EditingMetricsCollector", "error while closing the metrics reporter", e);
        }
    }

    public final void f(int i2, cb4 cb4Var, fb4 fb4Var) {
        EditingSession editingSession;
        EditingEndedEvent.Builder errorCode = a(3).setErrorCode(f.get(cb4Var.a, 1));
        if (i2 != -1) {
            errorCode.setFinalProgressPercent(i2);
        }
        h(errorCode, fb4Var);
        ArrayList c = c(fb4Var.q);
        for (int i3 = 0; i3 < c.size(); i3++) {
            errorCode.addInputMediaItemInfo((MediaItemInfo) c.get(i3));
        }
        errorCode.setOutputMediaItemInfo(d(fb4Var));
        EditingEndedEvent build = errorCode.build();
        ny3 ny3Var = this.e;
        if (!ny3Var.b && (editingSession = ny3Var.a) != null) {
            editingSession.reportEditingEndedEvent(build);
            ny3Var.b = true;
        }
        try {
            eu2.s(ny3Var);
        } catch (Exception e) {
            tgg.e("EditingMetricsCollector", "error while closing the metrics reporter", e);
        }
    }

    public final void g(fb4 fb4Var) {
        EditingSession editingSession;
        EditingEndedEvent.Builder finalProgressPercent = a(1).setFinalProgressPercent(100.0f);
        h(finalProgressPercent, fb4Var);
        ArrayList c = c(fb4Var.q);
        for (int i2 = 0; i2 < c.size(); i2++) {
            finalProgressPercent.addInputMediaItemInfo((MediaItemInfo) c.get(i2));
        }
        finalProgressPercent.setOutputMediaItemInfo(d(fb4Var));
        EditingEndedEvent build = finalProgressPercent.build();
        ny3 ny3Var = this.e;
        if (!ny3Var.b && (editingSession = ny3Var.a) != null) {
            editingSession.reportEditingEndedEvent(build);
            ny3Var.b = true;
        }
        try {
            eu2.s(ny3Var);
        } catch (Exception e) {
            tgg.e("EditingMetricsCollector", "error while closing the metrics reporter", e);
        }
    }

    public final void h(EditingEndedEvent.Builder builder, fb4 fb4Var) {
        gj9 gj9Var = fb4Var.q;
        boolean a = gth.a(gj9Var, new c20((byte) 3));
        boolean a2 = gth.a(gj9Var, new c20((byte) 4));
        if (a) {
            if (fb4Var.f != null) {
                builder.addOperationType(2L);
            } else {
                builder.addOperationType(32L);
            }
        }
        if (a2) {
            if (fb4Var.m != null) {
                builder.addOperationType(1L);
            } else {
                builder.addOperationType(16L);
            }
        }
        if (this.b) {
            builder.addOperationType(8L);
        }
        if (this.c) {
            builder.addOperationType(4L);
        }
    }
}
