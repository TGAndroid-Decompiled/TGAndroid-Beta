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
public abstract class g59 {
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

    public static void a(RecyclerView recyclerView) {
        recyclerView.I0();
        vf9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof tb6) {
            ((tb6) layoutManager).g1(0, 0);
        } else {
            recyclerView.B0(0);
        }
    }

    public static int b(int i, int i2, int i3, int i4) {
        return i | i2 | i3 | 128 | i4;
    }

    public static boolean c(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            if (!z || i2 != 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static float d(float f, float f2, float f3, float f4) {
        return f4 - ((f - f2) * f3);
    }

    public static int e(float f, float f2, int i) {
        return Math.max(i, Math.round(f / f2));
    }

    public static int f(float f, int i, int i2) {
        return i2 - (i - nm.M(f));
    }

    public static int g(int i, int i2, int i3, int i4) {
        return ((i * i2) / i3) + i4;
    }

    public static dz0 h(int i, wie wieVar, Context context, boolean z) {
        dz0 dz0Var = new dz0(i, wieVar, context, z);
        dz0Var.D();
        return dz0Var;
    }

    public static Bundle i(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(str, i);
        return bundle;
    }

    public static LinearLayout j(Context context, int i) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(i);
        return linearLayout;
    }

    public static TextView k(Context context, int i, float f) {
        TextView textView = new TextView(context);
        textView.setTextSize(i, f);
        return textView;
    }

    public static TextView l(LinearLayout linearLayout, TextView textView, LinearLayout.LayoutParams layoutParams, Context context) {
        linearLayout.addView(textView, layoutParams);
        return new TextView(context);
    }

    public static void m(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.translate(f4, f3 - (f / f2));
    }

    public static void n(int i, String str, ArrayList arrayList) {
        arrayList.add(new gk9(i, str));
    }

    public static void o(TextPaint textPaint, float f) {
        textPaint.setTextSize(f);
        textPaint.setTypeface(nm.o());
    }

    public static void p(TextView textView, int i, String str, int i2) {
        textView.setGravity(i);
        textView.setText(ki6.M0(i2, str));
    }

    public static void q(String str, String str2, int i, Object[] objArr, TextView textView) {
        textView.setText(nm.X2(ki6.a0(str, str2, i, objArr)));
    }

    public static void r(String str, StringBuilder sb) {
        sb.append(str);
        tg4.b(sb.toString());
    }

    public static boolean s(String str, String str2, String str3) {
        return str3.contains(str + str2);
    }

    public static boolean t(TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument) {
        if (tL_inputMediaUploadedDocument != null) {
            return true;
        }
        return false;
    }

    public static float u(float f, float f2, float f3, float f4) {
        return (f3 - (f / f2)) * f4;
    }

    public static int v(float f, int i, int i2) {
        return nm.M(f) + i + i2;
    }

    public static int w(int i, int i2, int i3, int i4) {
        return Math.max(i4, Math.min(Math.max(i, i2), i3));
    }

    public static int x(float f, int i, int i2) {
        return (nm.M(f) * i) + i2;
    }

    public static int y(int i, int i2, int i3, int i4) {
        return Math.max(i4, Math.min(Math.min(i, i2), i3));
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
