package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.CheckBoxBase;
public final class cq9 extends FrameLayout implements tue, zse {
    public yl9 H;
    public boolean I;
    public boolean J;
    public gl9 K;
    public String L;
    public int M;
    public pf9 N;
    public Drawable O;
    public ne4 P;
    public final RectF Q;
    public boolean R;
    public int S;
    public hm T;
    public int U;
    public int V;
    public boolean W;
    public final wue a;
    public Drawable a0;
    public final LinearLayout b;
    public int b0;
    public final View c;
    public boolean c0;
    public final w8 d;
    public final Paint d0;
    public final ti8 e;
    public final gk9 f;
    public final gk9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public hm0 y;

    public cq9(Context context, wue wueVar) {
        super(context);
        this.r = new ArrayList();
        this.Q = new RectF();
        this.U = -1;
        this.V = -1;
        this.d0 = new Paint(1);
        this.a = wueVar;
        setPadding(pm.M(16.0f), pm.M(5.0f), pm.M(16.0f), pm.M(4.66f));
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        View view = new View(context);
        this.c = view;
        linearLayout.addView(view, new LinearLayout.LayoutParams(0, -2));
        w8 w8Var = new w8(this, context);
        this.d = w8Var;
        w8Var.setGravity(8388627);
        w8Var.setPaddingRelative(pm.M(6.0f), 0, 0, 0);
        w8Var.setSingleLine(true);
        w8Var.setIncludeFontPadding(false);
        w8Var.setTextSize(1, 16.0f);
        linearLayout.addView(w8Var, g2i.o(18, -2));
        ti8 ti8Var = new ti8(context, wueVar);
        this.e = ti8Var;
        ti8Var.setVisibility(8);
        ti8Var.setOnClickListener(new yp9(this, (byte) 0));
        linearLayout.addView(ti8Var, g2i.o(18, -2));
        gk9 gk9Var = new gk9(context, wueVar);
        this.f = gk9Var;
        gk9Var.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        gk9Var.setListener(new fx6(this, (byte) 23));
        gk9Var.setDelegate(new vv3(this) {
            public final cq9 b;

            {
                this.b = this;
            }

            @Override
            public final void l() {
                byte b = r2;
                cq9 cq9Var = this.b;
                switch (b) {
                    case 0:
                        if (!cq9Var.W && cq9Var.y != null) {
                            cq9Var.K();
                            cq9.b(cq9Var.y.b, cq9Var.f.getText());
                            yl9 yl9Var = cq9Var.H;
                            if (yl9Var != null) {
                                yl9Var.a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (cq9Var.y != null) {
                            cq9Var.v();
                            yl9 yl9Var2 = cq9Var.H;
                            if (yl9Var2 != null) {
                                yl9Var2.a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        gk9Var.setOnFocusChangeListener(new au0(this, (byte) 17));
        linearLayout.addView(gk9Var, g2i.l(1.0f, 0, -2));
        addView(linearLayout, g2i.e(-1, -2, 51));
        gk9 gk9Var2 = new gk9(context, wueVar);
        this.h = gk9Var2;
        gk9Var2.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(1.0f));
        gk9Var2.setAllowNewlines(false);
        gk9Var2.setInputType(147457);
        gk9Var2.setListener(new m59(this, (byte) 8));
        gk9Var2.setDelegate(new vv3(this) {
            public final cq9 b;

            {
                this.b = this;
            }

            @Override
            public final void l() {
                byte b = r2;
                cq9 cq9Var = this.b;
                switch (b) {
                    case 0:
                        if (!cq9Var.W && cq9Var.y != null) {
                            cq9Var.K();
                            cq9.b(cq9Var.y.b, cq9Var.f.getText());
                            yl9 yl9Var = cq9Var.H;
                            if (yl9Var != null) {
                                yl9Var.a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (cq9Var.y != null) {
                            cq9Var.v();
                            yl9 yl9Var2 = cq9Var.H;
                            if (yl9Var2 != null) {
                                yl9Var2.a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        gk9Var2.setVisibility(8);
        addView(gk9Var2, g2i.e(-1, -2, 51));
        I();
    }

    public static String E(String str) {
        if (str != null && !str.isEmpty()) {
            if (str.charAt(0) == '/') {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (charAt == ' ' || charAt == '\n' || charAt == '\t') {
                        return null;
                    }
                }
                return str;
            }
        }
        return null;
    }

    public static void b(wjc wjcVar, CharSequence charSequence) {
        wjcVar.text = eq9.f(charSequence);
    }

    public static void c(wjc wjcVar, String str) {
        ?? urcVar = new urc();
        urcVar.text_plain = str;
        wjcVar.text = urcVar;
    }

    private String getHint() {
        int i;
        hm0 hm0Var = this.y;
        if (hm0Var != null) {
            wjc wjcVar = hm0Var.b;
            if (wjcVar instanceof wkc) {
                if (hm0Var.p) {
                    i = 2131753967;
                } else {
                    i = 2131753983;
                }
                return rf6.M0(i, null);
            } else if (wjcVar instanceof xkc) {
                return rf6.M0(2131753982, null);
            } else {
                if (wjcVar instanceof ykc) {
                    return rf6.M0(2131753981, null);
                }
                if (wjcVar instanceof zkc) {
                    return rf6.M0(2131753980, null);
                }
                if (wjcVar instanceof alc) {
                    return rf6.M0(2131753979, null);
                }
                if (wjcVar instanceof blc) {
                    return rf6.M0(2131753978, null);
                }
                if (wjcVar instanceof llc) {
                    return rf6.M0(2131753972, null);
                }
                if (wjcVar instanceof dkc) {
                    return rf6.M0(2131753969, null);
                }
                if (wjcVar instanceof mlc) {
                    return rf6.M0(2131753969, null);
                }
                if (hm0Var.q) {
                    return rf6.M0(2131753968, null);
                }
            }
        }
        return null;
    }

    public static void h(wjc wjcVar) {
        if (wjcVar instanceof dkc) {
            dkc dkcVar = (dkc) wjcVar;
            if (dkcVar.caption_text == null) {
                dkcVar.caption_text = new urc();
            }
        } else if (wjcVar instanceof mlc) {
            mlc mlcVar = (mlc) wjcVar;
            if (mlcVar.caption_text == null) {
                mlcVar.caption_text = new urc();
            }
        }
    }

    public static urc i(wjc wjcVar) {
        if (wjcVar instanceof dkc) {
            return ((dkc) wjcVar).caption_text;
        }
        if (wjcVar instanceof mlc) {
            return ((mlc) wjcVar).caption_text;
        }
        return null;
    }

    public static boolean k(gk9 gk9Var, int i, int i2, int i3, int i4) {
        if (gk9Var.length() != 0 || i3 < i || i3 > gk9Var.getWidth() + i || i4 < i2 || i4 > gk9Var.getHeight() + i2) {
            return false;
        }
        return true;
    }

    public static boolean n(wjc wjcVar) {
        if (!(wjcVar instanceof dkc) && !(wjcVar instanceof mlc)) {
            return false;
        }
        return true;
    }

    public static int p(String str) {
        if (str == null) {
            return 0;
        }
        String lowerCase = str.trim().toLowerCase();
        if (!lowerCase.equals("/img") && !lowerCase.equals("/pic") && !lowerCase.equals("/image") && !lowerCase.equals("/picture") && !lowerCase.equals("/photo")) {
            if (!lowerCase.equals("/vid") && !lowerCase.equals("/video")) {
                if (!lowerCase.equals("/audio") && !lowerCase.equals("/music")) {
                    if (!lowerCase.equals("/map") && !lowerCase.equals("/location") && !lowerCase.equals("/loc")) {
                        if (!lowerCase.equals("/latex") && !lowerCase.equals("/equation") && !lowerCase.equals("/math")) {
                            if (!lowerCase.equals("/toggle") && !lowerCase.equals("/details")) {
                                if (!lowerCase.equals("/button")) {
                                    return 0;
                                }
                                return 7;
                            }
                            return 6;
                        }
                        return 3;
                    }
                    return 2;
                }
                return 1;
            }
            return 5;
        }
        return 4;
    }

    public static h86 q(hm0 hm0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str != null && hm0Var != null) {
            String trim = str.trim();
            int i3 = 2;
            if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
                return new h86(new TLObject(), 0, 0);
            }
            String lowerCase = trim.toLowerCase();
            if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
                return new h86(u(charAt - '0'), hm0Var.c, hm0Var.d);
            }
            if (!lowerCase.equals("/code") && !lowerCase.equals("/pre") && !lowerCase.equals("/preformatted")) {
                if (lowerCase.equals("/footer")) {
                    return new h86(new TLObject(), 0, 0);
                }
                if (!lowerCase.equals("/quote") && !lowerCase.equals("/blockquote")) {
                    if (lowerCase.equals("/pullquote")) {
                        ?? tLObject = new TLObject();
                        tLObject.caption_text = new urc();
                        return new h86(tLObject, 0, 0);
                    } else if (lowerCase.equals("/table") || lowerCase.startsWith("/table ")) {
                        if (lowerCase.length() > 7) {
                            String trim2 = lowerCase.substring(7).trim();
                            int indexOf = trim2.indexOf(120);
                            if (indexOf < 0) {
                                indexOf = trim2.indexOf(88);
                            }
                            if (indexOf > 0) {
                                try {
                                    i2 = Math.max(1, Math.min(20, Integer.parseInt(trim2.substring(0, indexOf).trim())));
                                    try {
                                        i3 = Math.max(1, Math.min(20, Integer.parseInt(trim2.substring(indexOf + 1).trim())));
                                    } catch (NumberFormatException unused) {
                                    }
                                } catch (NumberFormatException unused2) {
                                    i2 = 2;
                                }
                                i = i3;
                                i3 = i2;
                                return new h86(t(i3, i), 0, 0);
                            }
                        }
                        i = 2;
                        return new h86(t(i3, i), 0, 0);
                    } else {
                        return null;
                    }
                }
                ?? tLObject2 = new TLObject();
                tLObject2.caption_text = new urc();
                return new h86(tLObject2, 0, 0);
            }
            return new h86(new llc(), 0, 0);
        }
        return null;
    }

    public static h86 r(hm0 hm0Var, String str) {
        int length;
        boolean z;
        char charAt;
        if (hm0Var != null && str != null && (length = str.length()) >= 2) {
            int i = length - 1;
            if (str.charAt(i) == ' ') {
                wjc wjcVar = hm0Var.b;
                boolean z2 = wjcVar instanceof ilc;
                if (!(wjcVar instanceof wkc) && !(wjcVar instanceof xkc) && !(wjcVar instanceof ykc) && !(wjcVar instanceof zkc) && !(wjcVar instanceof alc) && !(wjcVar instanceof blc)) {
                    z = false;
                } else {
                    z = true;
                }
                if (str.charAt(0) == '#' && (z2 || z)) {
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        if (str.charAt(i3) == '#') {
                            i2++;
                        } else {
                            return null;
                        }
                    }
                    if (i2 >= 1 && i2 <= 6) {
                        return new h86(u(i2), hm0Var.c, hm0Var.d);
                    }
                    return null;
                } else if (z2) {
                    if (hm0Var.c == 0 && length == 2) {
                        char charAt2 = str.charAt(0);
                        if (charAt2 != '-' && charAt2 != '*' && charAt2 != '+') {
                            if (charAt2 == '|') {
                                ?? tLObject = new TLObject();
                                tLObject.caption_text = new urc();
                                return new h86(tLObject, 0, 0);
                            }
                        } else {
                            ?? tLObject2 = new TLObject();
                            c(tLObject2, "");
                            return new h86(tLObject2, 1, 0);
                        }
                    }
                    if (hm0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
                        return s(false);
                    }
                    if (hm0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
                        char charAt3 = str.charAt(1);
                        if (charAt3 == ' ') {
                            return s(false);
                        }
                        if (charAt3 == 'x' || charAt3 == 'X') {
                            return s(true);
                        }
                    }
                    if (hm0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
                        ?? tLObject3 = new TLObject();
                        c(tLObject3, "");
                        return new h86(tLObject3, 1, 1);
                    } else if (hm0Var.c == 0 && length == 4) {
                        char charAt4 = str.charAt(0);
                        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
                            return new h86(new TLObject(), 0, 0);
                        }
                        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
                            return new h86(new llc(), 0, 0);
                        }
                        return null;
                    } else {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static h86 s(boolean z) {
        ?? tLObject = new TLObject();
        c(tLObject, "");
        return new h86(tLObject, 1, 0, true, z);
    }

    public static slc t(int i, int i2) {
        slc slcVar = new slc();
        slcVar.bordered = true;
        slcVar.striped = false;
        slcVar.title = new urc();
        slcVar.rows = new ArrayList<>();
        for (int i3 = 0; i3 < i; i3++) {
            lmc lmcVar = new lmc();
            lmcVar.cells = new ArrayList<>();
            for (int i4 = 0; i4 < i2; i4++) {
                lmcVar.cells.add(gqe.f());
            }
            slcVar.rows.add(lmcVar);
        }
        return slcVar;
    }

    public static wjc u(int i) {
        switch (i) {
            case 1:
                return new TLObject();
            case 2:
                return new TLObject();
            case 3:
                return new TLObject();
            case 4:
                return new TLObject();
            case 5:
                return new TLObject();
            case 6:
                return new TLObject();
            default:
                return null;
        }
    }

    public static boolean x(gk9 gk9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = gk9Var.getLayout();
        if (layout != null && gk9Var.length() != 0) {
            int paddingLeft = i3 - (gk9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (gk9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = pm.M(24.0f);
                int max = Math.max(0, (gk9Var.getWidth() - gk9Var.getPaddingLeft()) - gk9Var.getPaddingRight());
                float f = M;
                float max2 = Math.max(0.0f, layout.getLineLeft(lineForVertical) - f);
                float min = Math.min(max, layout.getLineRight(lineForVertical) + f);
                float f2 = paddingLeft;
                if (f2 >= max2 && f2 <= min) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String y(wjc wjcVar) {
        if (wjcVar == null) {
            return null;
        }
        return eq9.l(wjcVar.text);
    }

    public static SpannableStringBuilder z(wjc wjcVar) {
        if (wjcVar == null) {
            return null;
        }
        return eq9.r(wjcVar.text, wjcVar, true);
    }

    public final void A() {
        this.f.P();
    }

    public final void B() {
        Runnable runnable = this.K;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.K = null;
        }
        hm0 hm0Var = this.y;
        if (hm0Var != null) {
            wjc wjcVar = hm0Var.b;
            if ((wjcVar instanceof llc) && !TextUtils.isEmpty(((llc) wjcVar).language)) {
                gl9 gl9Var = new gl9(this, (byte) 1);
                this.K = gl9Var;
                postDelayed(gl9Var, 100L);
                return;
            }
        }
        this.M++;
        Editable text = this.f.getText();
        if (text != null) {
            for (mk2 mk2Var : (mk2[]) text.getSpans(0, text.length(), mk2.class)) {
                text.removeSpan(mk2Var);
            }
        }
        this.L = null;
    }

    public final void C(rj9 rj9Var) {
        if (this.H != null && this.y != null && rj9Var != null) {
            List<String> list = rj9Var.c;
            if (!list.isEmpty()) {
                for (String str : list) {
                    int p = p(str);
                    if (p != 0) {
                        this.H.c(this.y, p);
                        return;
                    }
                    h86 q = q(this.y, str);
                    if (q == null) {
                        q = r(this.y, of4.r(str, " "));
                        continue;
                    }
                    if (q != null) {
                        this.H.d(this.y, (wjc) q.f, q.b, q.c, q.d, q.e);
                        return;
                    }
                }
            }
        }
    }

    public final void D(Editable editable) {
        pn[] pnVarArr;
        hm0 hm0Var = this.y;
        if (hm0Var != null && om9.H3(hm0Var.b) && qp8.B(editable)) {
            gk9 gk9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = gk9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((gk9Var.getTextSize() * 0.85f) / 1.2f));
            for (tx3 tx3Var : (tx3[]) editable.getSpans(0, editable.length(), tx3.class)) {
                tx3Var.b = 0.85f;
            }
            for (pn pnVar : (pn[]) editable.getSpans(0, editable.length(), pn.class)) {
                pnVar.replaceFontMetrics(fontMetricsInt);
                pnVar.setSize(max);
            }
        }
    }

    public final void F() {
        yl9 yl9Var;
        int i;
        int i2;
        hm0 hm0Var = this.y;
        if (hm0Var != null && hm0Var.c > 0 && (yl9Var = this.H) != null) {
            int b = yl9Var.b(hm0Var);
            int a = this.H.a(this.y);
            hm0 hm0Var2 = this.y;
            if (hm0Var2.n) {
                if (hm0Var2.l <= 0) {
                    b = 0;
                } else {
                    b = pm.M(((i2 - 1) << 4) + 10);
                }
            }
            hm0 hm0Var3 = this.y;
            if (hm0Var3.o) {
                if (hm0Var3.m <= 0) {
                    a = 0;
                } else {
                    a = pm.M(((i - 1) << 4) + 10);
                }
            }
            if (b != getPaddingTop() || a != getPaddingBottom()) {
                setPadding(getPaddingLeft(), b, getPaddingRight(), a);
            }
        }
    }

    public final void G() {
        hm0 hm0Var = this.y;
        gk9 gk9Var = this.f;
        gk9 gk9Var2 = this.h;
        if (hm0Var != null && n(hm0Var.b) && (gk9Var.length() > 0 || gk9Var2.length() > 0)) {
            if (gk9Var2.getVisibility() != 0) {
                gk9Var2.setVisibility(0);
                requestLayout();
            }
        } else if (gk9Var2.getVisibility() != 8) {
            if (gk9Var2.isFocused()) {
                gk9Var.requestFocus();
            }
            gk9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        gk9 gk9Var = this.f;
        if (gk9Var.getText() != null) {
            Editable text = gk9Var.getText();
            int i2 = -1;
            if (m() && ((dkc) this.y.b).collapsed && (layout = gk9Var.getLayout()) != null && layout.getLineCount() > 3 && (lineStart = layout.getLineStart(3)) < (i = text.length())) {
                i2 = lineStart;
            } else {
                i = -1;
            }
            if (i2 == this.U && i == this.V) {
                return;
            }
            this.W = true;
            try {
                hm hmVar = this.T;
                if (hmVar != null) {
                    text.removeSpan(hmVar);
                }
                if (i2 >= 0) {
                    hm hmVar2 = this.T;
                    if (hmVar2 == null) {
                        hmVar2 = new hm(this, (byte) 2);
                        this.T = hmVar2;
                    }
                    text.setSpan(hmVar2, i2, i, 33);
                }
                this.W = false;
                this.U = i2;
                this.V = i;
            } catch (Throwable th) {
                this.W = false;
                throw th;
            }
        }
    }

    public final void I() {
        this.f.updateColors();
        gk9 gk9Var = this.h;
        if (gk9Var != null) {
            gk9Var.updateColors();
        }
        int i = ave.A6;
        wue wueVar = this.a;
        this.d.setTextColor(ave.u0(i, wueVar));
        if (this.O != null) {
            int u0 = ave.u0(ave.xi, wueVar);
            Drawable drawable = this.O;
            if (drawable != this.a0 || u0 != this.b0) {
                this.a0 = drawable;
                this.b0 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        pf9 pf9Var = this.N;
        if (pf9Var != null) {
            a8i.a(pf9Var, wueVar);
        }
    }

    public final void J(wjc wjcVar, boolean z) {
        float f;
        boolean z2 = wjcVar instanceof llc;
        LinearLayout linearLayout = this.s;
        if (!z2) {
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        if (linearLayout != null && z) {
            pm.F2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = ave.c6;
            bwe.R(linearLayout3, ave.W(ave.u0(i, this.a), pm.M(3.0f), pm.M(3.0f)), null, bwe.M(i), this.a);
            this.s.setPadding(pm.M(6.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
            addView(this.s, g2i.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, g2i.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(2131230877);
            this.s.addView(this.x, g2i.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            fs8 fs8Var = tk2.a;
            synchronized (fs8Var.a) {
                if (!fs8Var.f) {
                    fs8Var.b.execute(new zr8(fs8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new yp9(this, (byte) 1));
            this.s.setOnLongClickListener(new Object());
        }
        String str = ((llc) wjcVar).language;
        int i2 = ave.A6;
        int u0 = ave.u0(i2, this.a);
        float f2 = 0.75f;
        if (TextUtils.isEmpty(str)) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        ave.q1(f, u0);
        if (TextUtils.isEmpty(str)) {
            f2 = 0.5f;
        }
        xve K = bwe.K(f2, i2);
        ImageView imageView2 = this.x;
        wue wueVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f3 = K.d;
        int P = bwe.P(i3, -1, 2, f3, wueVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        bwe.N(imageView2, 5, i3, -1, 2, f3, wueVar, P, porterDuffColorFilter).h = mode;
        bwe.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(rf6.M0(2131753970, null));
        } else {
            textView2.setText(w77.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        Typeface typeface;
        hm0 hm0Var = this.y;
        boolean z = false;
        if (hm0Var != null && hm0Var.d > 0) {
            gk9 gk9Var = this.f;
            if (gk9Var.length() > 0 && (gk9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        if (z) {
            typeface = pm.o();
        } else {
            typeface = null;
        }
        this.d.setTypeface(typeface);
        hm0 hm0Var2 = this.y;
        if (hm0Var2 != null && hm0Var2.d > 0) {
            a(hm0Var2);
        }
    }

    public final void a(hm0 hm0Var) {
        int i;
        int f;
        int i2;
        hm0 hm0Var2;
        int i3;
        String l;
        int i4 = hm0Var.c;
        ti8 ti8Var = this.e;
        w8 w8Var = this.d;
        View view = this.c;
        if (i4 <= 0) {
            view.setVisibility(8);
            w8Var.setVisibility(8);
            ti8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = pm.M(24.0f) * (i4 - 1);
        view.setLayoutParams(layoutParams);
        if (i4 > 1) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (hm0Var.e) {
            w8Var.setVisibility(8);
            ti8Var.setVisibility(0);
            ((CheckBoxBase) ti8Var.b).f(-1, hm0Var.f, false);
            return;
        }
        ti8Var.setVisibility(8);
        w8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) w8Var.getLayoutParams();
        if (hm0Var.d == 0) {
            f = pm.M(18.0f);
        } else {
            yl9 yl9Var = this.H;
            if (yl9Var != null) {
                TextPaint paint = w8Var.getPaint();
                ArrayList arrayList = yl9Var.a.w3;
                int indexOf = arrayList.indexOf(hm0Var);
                if (indexOf >= 0 && (i2 = hm0Var.c) > 0 && hm0Var.d > 0) {
                    int i5 = indexOf;
                    while (i5 > 0) {
                        hm0 hm0Var3 = (hm0) arrayList.get(i5 - 1);
                        int i6 = hm0Var3.c;
                        if (i6 < i2 || (i6 == i2 && hm0Var3.d <= 0)) {
                            break;
                        }
                        i5--;
                    }
                    int i7 = indexOf + 1;
                    while (i7 < arrayList.size() && (i3 = (hm0Var2 = (hm0) arrayList.get(i7)).c) >= i2 && (i3 != i2 || hm0Var2.d > 0)) {
                        i7++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(pm.o());
                    float f2 = 0.0f;
                    while (i5 < i7) {
                        hm0 hm0Var4 = (hm0) arrayList.get(i5);
                        if (hm0Var4.c == i2 && hm0Var4.d > 0) {
                            f2 = Math.max(f2, paint2.measureText(hm0Var4.d + "."));
                        }
                        i5++;
                    }
                    f = zo6.f(10.0f, (int) Math.ceil(f2), pm.M(28.0f));
                } else {
                    f = zo6.f(10.0f, (int) Math.ceil(paint.measureText(loa.l(new StringBuilder(), hm0Var.d, "."))), pm.M(28.0f));
                }
            } else {
                int M = pm.M(28.0f);
                TextPaint paint3 = w8Var.getPaint();
                f = zo6.f(10.0f, (int) Math.ceil(paint3.measureText(hm0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != f) {
            layoutParams2.width = f;
            w8Var.setLayoutParams(layoutParams2);
        }
        if (hm0Var.d == 0) {
            l = "";
        } else {
            l = loa.l(new StringBuilder(), hm0Var.d, ".");
        }
        w8Var.setText(l);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.xi));
    }

    public final void d(defpackage.hm0 r27, defpackage.yl9 r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq9.d(hm0, yl9, boolean):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq9.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (j() && this.P != null) {
            boolean contains = this.Q.contains(motionEvent.getX(), motionEvent.getY());
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3 && this.R) {
                            this.R = false;
                            this.P.d(false);
                            return true;
                        }
                    } else if (this.R) {
                        this.P.d(contains);
                        return true;
                    }
                } else if (this.R) {
                    this.R = false;
                    this.P.d(false);
                    if (contains && m()) {
                        dkc dkcVar = (dkc) this.y.b;
                        dkcVar.collapsed = !dkcVar.collapsed;
                        H();
                        invalidate();
                        yl9 yl9Var = this.H;
                        if (yl9Var != null) {
                            om9 om9Var = yl9Var.a;
                            dl9 dl9Var = om9Var.U3;
                            if (dl9Var != null) {
                                dl9Var.g();
                            }
                            om9Var.s3.onContentChanged();
                        }
                    }
                    return true;
                }
            } else if (contains) {
                this.R = true;
                this.P.d(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final int e(int i, int i2) {
        Layout layout;
        ne4 ne4Var;
        int M;
        boolean z;
        if (j()) {
            gk9 gk9Var = this.h;
            if (gk9Var.getVisibility() == 0 && (layout = gk9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.P == null) {
                    this.P = new ne4(this);
                }
                boolean z2 = true;
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + gk9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + gk9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + gk9Var.getPaddingTop() + measuredHeight;
                int M2 = pm.M(3.333f);
                this.P.getClass();
                float A = zo6.A(16.0f, i, M2) - ((pm.M(23.66f) + ne4Var.a) + (pm.M(3.333f) << 1));
                this.P.getClass();
                int i3 = i2 - M2;
                float M3 = i3 - pm.M(17.66f);
                float f = i3;
                if (lineRight > A) {
                    z = true;
                } else {
                    z = false;
                }
                if (lineBottom <= M3 || lineTop >= f) {
                    z2 = false;
                }
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + pm.M(4.0f)) + M) + M2) - i2));
                }
            }
        }
        return 0;
    }

    @Override
    public final void f(ArrayList arrayList) {
        Layout layout;
        gk9 gk9Var = this.f;
        Layout layout2 = gk9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new lp9(layout2, gk9Var.getPaddingLeft() + gk9Var.getLeft() + linearLayout.getLeft(), gk9Var.getPaddingTop() + gk9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        gk9 gk9Var2 = this.h;
        if (gk9Var2.getVisibility() == 0 && (layout = gk9Var2.getLayout()) != null) {
            arrayList.add(new lp9(layout, gk9Var2.getPaddingLeft() + gk9Var2.getLeft(), gk9Var2.getPaddingTop() + gk9Var2.getTop(), (byte) 2));
        }
    }

    public final void g() {
        hm0 hm0Var = this.y;
        if (hm0Var != null) {
            h(hm0Var.b);
        }
        gk9 gk9Var = this.h;
        if (gk9Var.getVisibility() != 0) {
            gk9Var.setVisibility(0);
            requestLayout();
        }
        gk9Var.P();
        gk9Var.setSelection(gk9Var.length());
    }

    public gk9 getAuthorEditText() {
        return this.h;
    }

    public gk9 getEditText() {
        return this.f;
    }

    public hm0 getRow() {
        return this.y;
    }

    public ro4 getStyleDelegate() {
        return this.f;
    }

    public final boolean j() {
        Layout layout;
        if (!m() || (layout = this.f.getLayout()) == null || layout.getLineCount() <= 3) {
            return false;
        }
        return true;
    }

    public final boolean l() {
        if (this.h.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        hm0 hm0Var = this.y;
        if (hm0Var != null && (hm0Var.b instanceof dkc)) {
            return true;
        }
        return false;
    }

    public final void o(boolean z) {
        yl9 yl9Var;
        this.f.setHint(getHint());
        if (!z && (yl9Var = this.H) != null) {
            yl9Var.a.s3.o(this, null);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        gk9 gk9Var = this.h;
        if (gk9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        gk9Var.layout(paddingLeft, measuredHeight, gk9Var.getMeasuredWidth() + paddingLeft, gk9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        gk9 gk9Var = this.h;
        if (gk9Var.getVisibility() == 8) {
            this.S = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        gk9Var.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
        int measuredHeight = linearLayout.getMeasuredHeight() + getPaddingTop();
        int paddingBottom = getPaddingBottom() + gk9Var.getMeasuredHeight() + measuredHeight;
        int e = e(size, paddingBottom);
        this.S = e;
        setMeasuredDimension(size, paddingBottom + e);
    }

    public void setLocked(boolean z) {
        this.f.setLocked(z);
        this.h.setLocked(z);
    }

    public void setShowCommandBackground(boolean z) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        invalidate();
    }

    @Override
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof wk9) {
                ((wk9) getBackground()).a(ave.u0(ave.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void v() {
        hm0 hm0Var = this.y;
        if (hm0Var != null && n(hm0Var.b)) {
            wjc wjcVar = this.y.b;
            urc f = eq9.f(this.h.getText());
            if (wjcVar instanceof dkc) {
                ((dkc) wjcVar).caption_text = f;
            } else if (wjcVar instanceof mlc) {
                ((mlc) wjcVar).caption_text = f;
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable)) {
            ne4 ne4Var = this.P;
            if (ne4Var != null) {
                if (drawable != ((wo) ne4Var.e) && drawable != ((n69) ne4Var.f)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void w() {
        hm0 hm0Var = this.y;
        if (hm0Var != null) {
            b(hm0Var.b, this.f.getText());
        }
    }
}
