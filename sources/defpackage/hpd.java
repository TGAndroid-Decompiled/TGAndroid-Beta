package defpackage;

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;
public abstract class hpd {
    public static final int[] a = {l8c.la, l8c.Pc, l8c.Yd, l8c.Rc, l8c.Hd};
    public static final int[] b = {l8c.lb, l8c.Qc, l8c.dc, l8c.Sc, l8c.Nb};
    public static final int[] c = {l8c.ob, l8c.pb, l8c.qb};

    public static String a(h8c h8cVar, boolean z) {
        boolean o;
        int[] iArr;
        int i;
        Object obj;
        String str = "light";
        if (h8cVar != null) {
            o = h8cVar.a();
        } else {
            o = l8c.I.o();
        }
        if (z) {
            iArr = b;
        } else {
            iArr = a;
        }
        try {
            int b2 = b(h8cVar, z);
            if (o) {
                i = -16777216;
            } else {
                i = -1;
            }
            int s = l8c.s(i, b2);
            int u0 = l8c.u0(iArr[1], h8cVar);
            int u02 = l8c.u0(iArr[2], h8cVar);
            int u03 = l8c.u0(iArr[3], h8cVar);
            int u04 = l8c.u0(iArr[4], h8cVar);
            int u05 = l8c.u0(l8c.xi, h8cVar);
            int u06 = l8c.u0(l8c.Bi, h8cVar);
            int s2 = l8c.s(s, l8c.q1(0.1f, u04));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bg_color", c(s, s));
            jSONObject.put("text_color", c(u0, s));
            jSONObject.put("hint_color", c(u02, s));
            jSONObject.put("link_color", c(u03, s));
            jSONObject.put("button_color", c(u05, s));
            jSONObject.put("button_text_color", c(u06, u05));
            jSONObject.put("secondary_bg_color", c(s2, s));
            jSONObject.put("accent_text_color", c(u04, s));
            jSONObject.put("subtitle_text_color", c(u02, s));
            jSONObject.put("destructive_text_color", c(l8c.u0(l8c.j7, h8cVar), s));
            jSONObject.put("section_bg_color", c(s, s));
            jSONObject.put("section_header_text_color", c(u04, s));
            jSONObject.put("section_separator_color", c(l8c.q1(0.12f, u0), s));
            jSONObject.put("header_bg_color", c(s2, s));
            jSONObject.put("bottom_bar_bg_color", c(s2, s));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("text", c(u04, s));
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
            tk4.g(e, true);
            StringBuilder sb = new StringBuilder("{\"colorScheme\":\"");
            if (o) {
                str = "dark";
            }
            return y50.k(sb, str, "\"}");
        }
    }

    public static int b(h8c h8cVar, boolean z) {
        int i;
        int i2;
        int i3;
        if (z) {
            i = b[0];
        } else {
            i = a[0];
        }
        int u0 = l8c.u0(i, h8cVar);
        if (z) {
            int[] iArr = c;
            int i4 = iArr[0];
            if (h8cVar != null) {
                i2 = h8cVar.j(i4);
            } else {
                i2 = l8c.dm.get(i4);
            }
            if (i2 != 0) {
                int red = Color.red(u0);
                int green = Color.green(u0);
                int blue = Color.blue(u0);
                int i5 = 1;
                for (int i6 : iArr) {
                    if (h8cVar != null) {
                        i3 = h8cVar.j(i6);
                    } else {
                        i3 = l8c.dm.get(i6);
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
                return Color.argb(Color.alpha(u0), red / i5, green / i5, blue / i5);
            }
        }
        return u0;
    }

    public static String c(int i, int i2) {
        int s = l8c.s(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(s)), Integer.valueOf(Color.green(s)), Integer.valueOf(Color.blue(s)));
    }

    public static String d(boolean z) {
        String str;
        StringBuilder sb = new StringBuilder("{\"colorScheme\":\"");
        if (z) {
            str = "dark";
        } else {
            str = "light";
        }
        return y50.k(sb, str, "\"}");
    }

    public static int e(h8c h8cVar, boolean z) {
        int i;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3 = 0;
        if (h8cVar == null ? l8c.I.o() : h8cVar.a()) {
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
            i = (i * 31) + l8c.u0(i4, h8cVar);
        }
        if (z) {
            for (int i5 : c) {
                int i6 = i * 31;
                if (h8cVar != null) {
                    i2 = h8cVar.j(i5);
                } else {
                    i2 = l8c.dm.get(i5);
                }
                i = i6 + i2;
            }
        }
        int u0 = (((l8c.u0(l8c.j7, h8cVar) + ((l8c.u0(l8c.Bi, h8cVar) + ((l8c.u0(l8c.xi, h8cVar) + (i * 31)) * 31)) * 31)) * 31) + yxa.S0) * 31;
        TextPaint textPaint = l8c.i2;
        if (textPaint != null) {
            i3 = Float.floatToIntBits(textPaint.getTextSize());
        }
        return z3a.k0() + ((u0 + i3) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", yxa.S0);
        TextPaint textPaint = l8c.i2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        int round = Math.round(z3a.k0() / cn.p);
        jSONObject.put("padding", "8px " + round + "px");
        return jSONObject;
    }
}
