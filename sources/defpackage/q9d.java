package defpackage;

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;
public abstract class q9d {
    public static final int[] a = {svb.ra, svb.Vc, svb.ee, svb.Xc, svb.Nd};
    public static final int[] b = {svb.rb, svb.Wc, svb.jc, svb.Yc, svb.Tb};
    public static final int[] c = {svb.ub, svb.vb, svb.wb};

    public static String a(nvb nvbVar, boolean z) {
        boolean o;
        int[] iArr;
        int i;
        Object obj;
        String str = "light";
        if (nvbVar != null) {
            o = nvbVar.b();
        } else {
            o = svb.I.o();
        }
        if (z) {
            iArr = b;
        } else {
            iArr = a;
        }
        try {
            int b2 = b(nvbVar, z);
            if (o) {
                i = -16777216;
            } else {
                i = -1;
            }
            int v = svb.v(i, b2);
            int w0 = svb.w0(iArr[1], nvbVar);
            int w02 = svb.w0(iArr[2], nvbVar);
            int w03 = svb.w0(iArr[3], nvbVar);
            int w04 = svb.w0(iArr[4], nvbVar);
            int w05 = svb.w0(svb.Di, nvbVar);
            int w06 = svb.w0(svb.Hi, nvbVar);
            int v2 = svb.v(v, svb.r1(0.1f, w04));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bg_color", c(v, v));
            jSONObject.put("text_color", c(w0, v));
            jSONObject.put("hint_color", c(w02, v));
            jSONObject.put("link_color", c(w03, v));
            jSONObject.put("button_color", c(w05, v));
            jSONObject.put("button_text_color", c(w06, w05));
            jSONObject.put("secondary_bg_color", c(v2, v));
            jSONObject.put("accent_text_color", c(w04, v));
            jSONObject.put("subtitle_text_color", c(w02, v));
            jSONObject.put("destructive_text_color", c(svb.w0(svb.p7, nvbVar), v));
            jSONObject.put("section_bg_color", c(v, v));
            jSONObject.put("section_header_text_color", c(w04, v));
            jSONObject.put("section_separator_color", c(svb.r1(0.12f, w0), v));
            jSONObject.put("header_bg_color", c(v2, v));
            jSONObject.put("bottom_bar_bg_color", c(v2, v));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("text", c(w04, v));
            JSONObject jSONObject3 = new JSONObject();
            if (!o) {
                obj = "light";
            } else {
                obj = "dark";
            }
            jSONObject3.put("colorScheme", obj);
            jSONObject3.put("params", jSONObject);
            jSONObject3.put("button", jSONObject2);
            jSONObject3.put("text", f());
            return jSONObject3.toString();
        } catch (Exception e) {
            if4.g(e, true);
            StringBuilder sb = new StringBuilder("{\"colorScheme\":\"");
            if (o) {
                str = "dark";
            }
            return f10.k(sb, str, "\"}");
        }
    }

    public static int b(nvb nvbVar, boolean z) {
        int i;
        int i2;
        int i3;
        if (z) {
            i = b[0];
        } else {
            i = a[0];
        }
        int w0 = svb.w0(i, nvbVar);
        if (z) {
            int[] iArr = c;
            int i4 = iArr[0];
            if (nvbVar != null) {
                i2 = nvbVar.l(i4);
            } else {
                i2 = svb.jm.get(i4);
            }
            if (i2 != 0) {
                int red = Color.red(w0);
                int green = Color.green(w0);
                int blue = Color.blue(w0);
                int i5 = 1;
                for (int i6 : iArr) {
                    if (nvbVar != null) {
                        i3 = nvbVar.l(i6);
                    } else {
                        i3 = svb.jm.get(i6);
                    }
                    if (i3 != 0) {
                        int red2 = Color.red(i3) + red;
                        int green2 = Color.green(i3) + green;
                        i5++;
                        blue = Color.blue(i3) + blue;
                        green = green2;
                        red = red2;
                    }
                }
                return Color.argb(Color.alpha(w0), red / i5, green / i5, blue / i5);
            }
        }
        return w0;
    }

    public static String c(int i, int i2) {
        int v = svb.v(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(v)), Integer.valueOf(Color.green(v)), Integer.valueOf(Color.blue(v)));
    }

    public static String d(boolean z) {
        String str;
        StringBuilder sb = new StringBuilder("{\"colorScheme\":\"");
        if (z) {
            str = "dark";
        } else {
            str = "light";
        }
        return f10.k(sb, str, "\"}");
    }

    public static int e(nvb nvbVar, boolean z) {
        int i;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3 = 0;
        if (nvbVar == null ? svb.I.o() : nvbVar.b()) {
            i = 1;
        } else {
            i = 0;
        }
        if (z) {
            iArr = b;
        } else {
            iArr = a;
        }
        for (int i4 : iArr) {
            i = (i * 31) + svb.w0(i4, nvbVar);
        }
        if (z) {
            for (int i5 : c) {
                int i6 = i * 31;
                if (nvbVar != null) {
                    i2 = nvbVar.l(i5);
                } else {
                    i2 = svb.jm.get(i5);
                }
                i = i6 + i2;
            }
        }
        int w0 = (((svb.w0(svb.p7, nvbVar) + ((svb.w0(svb.Hi, nvbVar) + ((svb.w0(svb.Di, nvbVar) + (i * 31)) * 31)) * 31)) * 31) + fma.R0) * 31;
        TextPaint textPaint = svb.o2;
        if (textPaint != null) {
            i3 = Float.floatToIntBits(textPaint.getTextSize());
        }
        return nt9.k0() + ((w0 + i3) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", fma.R0);
        TextPaint textPaint = svb.o2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        int round = Math.round(nt9.k0() / ul.p);
        jSONObject.put("padding", "8px " + round + "px");
        return jSONObject;
    }
}
