package defpackage;

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;
public abstract class bad {
    public static final int[] a = {jwb.ra, jwb.Vc, jwb.ee, jwb.Xc, jwb.Nd};
    public static final int[] b = {jwb.rb, jwb.Wc, jwb.jc, jwb.Yc, jwb.Tb};
    public static final int[] c = {jwb.ub, jwb.vb, jwb.wb};

    public static String a(ewb ewbVar, boolean z) {
        boolean o;
        int[] iArr;
        int i;
        Object obj;
        String str = "light";
        if (ewbVar != null) {
            o = ewbVar.b();
        } else {
            o = jwb.I.o();
        }
        if (z) {
            iArr = b;
        } else {
            iArr = a;
        }
        try {
            int b2 = b(ewbVar, z);
            if (o) {
                i = -16777216;
            } else {
                i = -1;
            }
            int v = jwb.v(i, b2);
            int w0 = jwb.w0(iArr[1], ewbVar);
            int w02 = jwb.w0(iArr[2], ewbVar);
            int w03 = jwb.w0(iArr[3], ewbVar);
            int w04 = jwb.w0(iArr[4], ewbVar);
            int w05 = jwb.w0(jwb.Di, ewbVar);
            int w06 = jwb.w0(jwb.Hi, ewbVar);
            int v2 = jwb.v(v, jwb.r1(0.1f, w04));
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
            jSONObject.put("destructive_text_color", c(jwb.w0(jwb.p7, ewbVar), v));
            jSONObject.put("section_bg_color", c(v, v));
            jSONObject.put("section_header_text_color", c(w04, v));
            jSONObject.put("section_separator_color", c(jwb.r1(0.12f, w0), v));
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
            lf4.g(e, true);
            StringBuilder sb = new StringBuilder("{\"colorScheme\":\"");
            if (o) {
                str = "dark";
            }
            return j10.k(sb, str, "\"}");
        }
    }

    public static int b(ewb ewbVar, boolean z) {
        int i;
        int i2;
        int i3;
        if (z) {
            i = b[0];
        } else {
            i = a[0];
        }
        int w0 = jwb.w0(i, ewbVar);
        if (z) {
            int[] iArr = c;
            int i4 = iArr[0];
            if (ewbVar != null) {
                i2 = ewbVar.l(i4);
            } else {
                i2 = jwb.jm.get(i4);
            }
            if (i2 != 0) {
                int red = Color.red(w0);
                int green = Color.green(w0);
                int blue = Color.blue(w0);
                int i5 = 1;
                for (int i6 : iArr) {
                    if (ewbVar != null) {
                        i3 = ewbVar.l(i6);
                    } else {
                        i3 = jwb.jm.get(i6);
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
        int v = jwb.v(i2, i);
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
        return j10.k(sb, str, "\"}");
    }

    public static int e(ewb ewbVar, boolean z) {
        int i;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3 = 0;
        if (ewbVar == null ? jwb.I.o() : ewbVar.b()) {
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
            i = (i * 31) + jwb.w0(i4, ewbVar);
        }
        if (z) {
            for (int i5 : c) {
                int i6 = i * 31;
                if (ewbVar != null) {
                    i2 = ewbVar.l(i5);
                } else {
                    i2 = jwb.jm.get(i5);
                }
                i = i6 + i2;
            }
        }
        int w0 = (((jwb.w0(jwb.p7, ewbVar) + ((jwb.w0(jwb.Hi, ewbVar) + ((jwb.w0(jwb.Di, ewbVar) + (i * 31)) * 31)) * 31)) * 31) + uma.R0) * 31;
        TextPaint textPaint = jwb.o2;
        if (textPaint != null) {
            i3 = Float.floatToIntBits(textPaint.getTextSize());
        }
        return au9.k0() + ((w0 + i3) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", uma.R0);
        TextPaint textPaint = jwb.o2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        int round = Math.round(au9.k0() / am.p);
        jSONObject.put("padding", "8px " + round + "px");
        return jSONObject;
    }
}
