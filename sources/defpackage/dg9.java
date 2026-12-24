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
public abstract class dg9 {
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
        gp9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof di6) {
            ((di6) layoutManager).g1(0, 0);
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
        return i2 - (i - cn.M(f));
    }

    public static int g(int i, int i2, int i3, int i4) {
        return Math.max(i4, Math.min(Math.max(i, i2), i3));
    }

    public static i01 h(int i, h8c h8cVar, Context context, boolean z) {
        i01 i01Var = new i01(i, h8cVar, context, z);
        i01Var.E();
        return i01Var;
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

    public static String m(int i, String str) {
        return str + i;
    }

    public static void n(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.translate(f4, f3 - (f / f2));
    }

    public static void o(int i, String str, ArrayList arrayList) {
        arrayList.add(new rt9(i, str));
    }

    public static void p(TextPaint textPaint, float f) {
        textPaint.setTextSize(f);
        textPaint.setTypeface(cn.o());
    }

    public static void q(TextView textView, int i, String str, int i2) {
        textView.setGravity(i);
        textView.setText(xo6.M0(i2, str));
    }

    public static void r(String str, String str2, int i, Object[] objArr, TextView textView) {
        textView.setText(cn.W2(xo6.a0(str, str2, i, objArr)));
    }

    public static void s(String str, StringBuilder sb) {
        sb.append(str);
        tk4.b(sb.toString());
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
        return cn.M(f) + i + i2;
    }

    public static int x(int i, int i2, int i3, int i4) {
        return Math.max(i4, Math.min(Math.min(i, i2), i3));
    }

    public static int y(float f, int i, int i2) {
        return (cn.M(f) * i) + i2;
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
