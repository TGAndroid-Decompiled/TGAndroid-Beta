package defpackage;

import android.hardware.DataSpace;
import android.media.metrics.EditingEndedEvent;
import android.media.metrics.EditingSession;
import android.media.metrics.MediaItemInfo;
import android.os.SystemClock;
import android.util.Size;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class p14 {
    public static final SparseIntArray f;
    public static final SparseIntArray g;
    public static final SparseIntArray h;
    public static final SparseIntArray i;
    public final long a = SystemClock.elapsedRealtime();
    public final boolean b;
    public final boolean c;
    public final String d;
    public final o14 e;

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

    public p14(o14 o14Var, String str, boolean z, boolean z2) {
        this.e = o14Var;
        this.d = str;
        this.b = z;
        this.c = z2;
    }

    public static long b(String str) {
        long j;
        if (vt7.i(str)) {
            j = 4;
        } else {
            j = 0;
        }
        if (vt7.m(str)) {
            j |= 2;
        }
        if (vt7.k(str)) {
            return j | 1;
        }
        return j;
    }

    public static ArrayList c(tq9 tq9Var) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < tq9Var.d; i2++) {
            se4 se4Var = (se4) tq9Var.get(i2);
            MediaItemInfo.Builder a = n14.a();
            a.setClipDurationMillis(ghe.n0(se4Var.a));
            String str = se4Var.e;
            if (str != null) {
                a.addCodecName(str);
            }
            String str2 = se4Var.d;
            if (str2 != null) {
                a.addCodecName(str2);
            }
            cx4 cx4Var = se4Var.c;
            if (cx4Var != null) {
                String str3 = cx4Var.t;
                String str4 = cx4Var.s;
                if (str4 != null) {
                    a.setContainerMimeType(str4);
                }
                if (str3 != null) {
                    a.addSampleMimeType(str3);
                    a.addDataType(b(str3));
                }
                float f2 = cx4Var.F;
                if (f2 != -1.0f) {
                    a.setVideoFrameRate(f2);
                }
                int i3 = cx4Var.A;
                if (i3 == -1) {
                    i3 = -1;
                }
                int i4 = cx4Var.B;
                if (i4 == -1) {
                    i4 = -1;
                }
                a.setVideoSize(new Size(i3, i4));
                lq2 lq2Var = cx4Var.L;
                if (lq2Var != null) {
                    a.setVideoDataSpace(DataSpace.pack(g.get(lq2Var.a, 0), i.get(lq2Var.c, 0), h.get(lq2Var.b, 0)));
                }
            }
            cx4 cx4Var2 = se4Var.b;
            if (cx4Var2 != null) {
                String str5 = cx4Var2.t;
                if (str5 != null) {
                    a.addSampleMimeType(str5);
                    a.addDataType(b(str5));
                }
                int i5 = cx4Var2.N;
                if (i5 != -1) {
                    a.setAudioChannelCount(i5);
                }
                int i6 = cx4Var2.P;
                if (i6 != -1) {
                    a.setAudioSampleRateHz(i6);
                }
            }
            arrayList.add(a.build());
        }
        return arrayList;
    }

    public static MediaItemInfo d(te4 te4Var) {
        MediaItemInfo.Builder a = n14.a();
        long j = te4Var.a;
        String str = te4Var.n;
        String str2 = te4Var.g;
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
        int i2 = te4Var.d;
        int i3 = -1;
        if (i2 != -1) {
            a.setAudioChannelCount(i2);
        }
        int i4 = te4Var.e;
        if (i4 != -2147483647) {
            a.setAudioSampleRateHz(i4);
        }
        String str3 = te4Var.f;
        if (str3 != null) {
            a.addCodecName(str3);
        }
        String str4 = te4Var.m;
        if (str4 != null) {
            a.addCodecName(str4);
        }
        a.setVideoSampleCount(te4Var.l);
        int i5 = te4Var.k;
        if (i5 == -1) {
            i5 = -1;
        }
        int i6 = te4Var.j;
        if (i6 != -1) {
            i3 = i6;
        }
        a.setVideoSize(new Size(i5, i3));
        lq2 lq2Var = te4Var.i;
        if (lq2Var != null) {
            a.setVideoDataSpace(DataSpace.pack(g.get(lq2Var.a, 0), i.get(lq2Var.c, 0), h.get(lq2Var.b, 0)));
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
        o14 o14Var = this.e;
        if (!o14Var.b && (editingSession = o14Var.a) != null) {
            editingSession.reportEditingEndedEvent(build);
            o14Var.b = true;
        }
        try {
            sw2.s(o14Var);
        } catch (Exception e) {
            rmf.e("EditingMetricsCollector", "error while closing the metrics reporter", e);
        }
    }

    public final void f(int i2, qe4 qe4Var, te4 te4Var) {
        EditingSession editingSession;
        EditingEndedEvent.Builder errorCode = a(3).setErrorCode(f.get(qe4Var.a, 1));
        if (i2 != -1) {
            errorCode.setFinalProgressPercent(i2);
        }
        h(errorCode, te4Var);
        ArrayList c = c(te4Var.q);
        for (int i3 = 0; i3 < c.size(); i3++) {
            errorCode.addInputMediaItemInfo((MediaItemInfo) c.get(i3));
        }
        errorCode.setOutputMediaItemInfo(d(te4Var));
        EditingEndedEvent build = errorCode.build();
        o14 o14Var = this.e;
        if (!o14Var.b && (editingSession = o14Var.a) != null) {
            editingSession.reportEditingEndedEvent(build);
            o14Var.b = true;
        }
        try {
            sw2.s(o14Var);
        } catch (Exception e) {
            rmf.e("EditingMetricsCollector", "error while closing the metrics reporter", e);
        }
    }

    public final void g(te4 te4Var) {
        EditingSession editingSession;
        EditingEndedEvent.Builder finalProgressPercent = a(1).setFinalProgressPercent(100.0f);
        h(finalProgressPercent, te4Var);
        ArrayList c = c(te4Var.q);
        for (int i2 = 0; i2 < c.size(); i2++) {
            finalProgressPercent.addInputMediaItemInfo((MediaItemInfo) c.get(i2));
        }
        finalProgressPercent.setOutputMediaItemInfo(d(te4Var));
        EditingEndedEvent build = finalProgressPercent.build();
        o14 o14Var = this.e;
        if (!o14Var.b && (editingSession = o14Var.a) != null) {
            editingSession.reportEditingEndedEvent(build);
            o14Var.b = true;
        }
        try {
            sw2.s(o14Var);
        } catch (Exception e) {
            rmf.e("EditingMetricsCollector", "error while closing the metrics reporter", e);
        }
    }

    public final void h(EditingEndedEvent.Builder builder, te4 te4Var) {
        tq9 tq9Var = te4Var.q;
        boolean a = hyg.a(tq9Var, new r20((byte) 3));
        boolean a2 = hyg.a(tq9Var, new r20((byte) 4));
        if (a) {
            if (te4Var.f != null) {
                builder.addOperationType(2L);
            } else {
                builder.addOperationType(32L);
            }
        }
        if (a2) {
            if (te4Var.m != null) {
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
