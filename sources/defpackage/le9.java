package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.TextPaint;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class le9 {
    public static String A(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "null";
                    }
                    return "ERROR";
                }
                return "CANCELLED";
            }
            return "AUDIO_REMOVED";
        }
        return "TRIMMED";
    }

    public static String B(int i) {
        switch (i) {
            case 1:
                return "IDLE";
            case 2:
                return "STARTING";
            case 3:
                return "RECORDING";
            case 4:
                return "PAUSING";
            case 5:
                return "PREVIEWING";
            case 6:
                return "RESUMING";
            case 7:
                return "FINISHING";
            case 8:
                return "COMPLETED";
            case 9:
                return "ERROR";
            case 10:
                return "RELEASED";
            default:
                return "null";
        }
    }

    public static o83 a(ywb ywbVar, byte[] bArr, int i) {
        sz5 p = uz5.p();
        ywbVar.q(bArr, 0, i, xwb.c, new uva(p, (byte) 25));
        return new o83(p.g());
    }

    public static void b(RecyclerView recyclerView) {
        recyclerView.I0();
        nn9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof ug6) {
            ((ug6) layoutManager).g1(0, 0);
        } else {
            recyclerView.B0(0);
        }
    }

    public static int c(int i, int i2, int i3, int i4) {
        return i | i2 | i3 | 128 | i4;
    }

    public static boolean d(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            if (!z || i2 != 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static float e(float f, float f2, float f3, float f4) {
        return f4 - ((f - f2) * f3);
    }

    public static int f(float f, float f2, int i) {
        return Math.max(i, Math.round(f / f2));
    }

    public static int g(float f, int i, int i2) {
        return i2 - (i - cm.M(f));
    }

    public static int h(int i, int i2, int i3, int i4) {
        return Math.max(i4, Math.min(Math.max(i, i2), i3));
    }

    public static jz0 i(int i, f6c f6cVar, Context context, boolean z) {
        jz0 jz0Var = new jz0(i, f6cVar, context, z);
        jz0Var.D();
        return jz0Var;
    }

    public static Bundle j(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(str, i);
        return bundle;
    }

    public static LinearLayout k(Context context, int i) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(i);
        return linearLayout;
    }

    public static String l(int i, String str) {
        return str + i;
    }

    public static StringBuilder m(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static void n(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.translate(f4, f3 - (f / f2));
    }

    public static void o(int i, String str, ArrayList arrayList) {
        arrayList.add(new zr9(i, str));
    }

    public static void p(TextPaint textPaint, float f) {
        textPaint.setTextSize(f);
        textPaint.setTypeface(cm.o());
    }

    public static void q(TextView textView, int i, String str, int i2) {
        textView.setGravity(i);
        textView.setText(on6.M0(i2, str));
    }

    public static void r(String str, String str2, int i, Object[] objArr, TextView textView) {
        textView.setText(cm.V2(on6.a0(str, str2, i, objArr)));
    }

    public static void s(String str, StringBuilder sb) {
        sb.append(str);
        pj4.b(sb.toString());
    }

    public static boolean t(String str, String str2, String str3) {
        return str3.contains(str + str2);
    }

    public static boolean u(TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument) {
        if (tL_inputMediaUploadedDocument != null) {
            return true;
        }
        return false;
    }

    public static float v(float f, float f2, float f3, float f4) {
        return (f3 - (f / f2)) * f4;
    }

    public static int w(float f, int i, int i2) {
        return cm.M(f) + i + i2;
    }

    public static int x(int i, int i2, int i3, int i4) {
        return Math.max(i4, Math.min(Math.min(i, i2), i3));
    }

    public static int y(float f, int i, int i2) {
        return (cm.M(f) * i) + i2;
    }

    public static String z(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "null";
                }
                return "SCREEN";
            }
            return "TORCH";
        }
        return "NONE";
    }
}
