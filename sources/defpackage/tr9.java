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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class tr9 extends FrameLayout implements otb, xrb {
    public qr9 E;
    public boolean F;
    public boolean G;
    public nm9 H;
    public String I;
    public int J;
    public jg9 K;
    public Drawable L;
    public re4 M;
    public final RectF N;
    public boolean O;
    public int P;
    public gl Q;
    public int R;
    public int S;
    public boolean T;
    public Drawable U;
    public int V;
    public boolean W;
    public final rtb a;
    public final Paint a0;
    public final LinearLayout b;
    public final View c;
    public final t8 d;
    public final xv8 e;
    public final ml9 f;
    public final ml9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public jl0 y;

    public tr9(Context context, rtb rtbVar) {
        super(context);
        this.r = new ArrayList();
        this.N = new RectF();
        this.R = -1;
        this.S = -1;
        this.a0 = new Paint(1);
        this.a = rtbVar;
        setPadding(ol.M(16.0f), ol.M(5.0f), ol.M(16.0f), ol.M(4.66f));
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        View view = new View(context);
        this.c = view;
        linearLayout.addView(view, new LinearLayout.LayoutParams(0, -2));
        t8 t8Var = new t8(this, context);
        this.d = t8Var;
        t8Var.setGravity(8388627);
        t8Var.setPaddingRelative(ol.M(6.0f), 0, 0, 0);
        t8Var.setSingleLine(true);
        t8Var.setIncludeFontPadding(false);
        t8Var.setTextSize(1, 16.0f);
        linearLayout.addView(t8Var, sye.o(18, -2));
        xv8 xv8Var = new xv8(context, rtbVar);
        this.e = xv8Var;
        xv8Var.setVisibility(8);
        xv8Var.setOnClickListener(new lr9(this, (byte) 0));
        linearLayout.addView(xv8Var, sye.o(18, -2));
        ml9 ml9Var = new ml9(context, rtbVar);
        this.f = ml9Var;
        ml9Var.setPadding(ol.M(2.0f), 0, ol.M(2.0f), 0);
        ml9Var.setListener(new or9(this));
        ml9Var.setDelegate(new xv3(this) {
            public final tr9 b;

            {
                this.b = this;
            }

            @Override
            public final void o() {
                byte b = r2;
                tr9 tr9Var = this.b;
                switch (b) {
                    case 0:
                        if (!tr9Var.T && tr9Var.y != null) {
                            tr9Var.K();
                            tr9.b(tr9Var.y.b, tr9Var.f.getText());
                            qr9 qr9Var = tr9Var.E;
                            if (qr9Var != null) {
                                ((hn9) qr9Var).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (tr9Var.y != null) {
                            tr9Var.v();
                            qr9 qr9Var2 = tr9Var.E;
                            if (qr9Var2 != null) {
                                ((hn9) qr9Var2).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ml9Var.setOnFocusChangeListener(new rt0(this, (byte) 17));
        linearLayout.addView(ml9Var, sye.l(1.0f, 0, -2));
        addView(linearLayout, sye.e(-1, -2, 51));
        ml9 ml9Var2 = new ml9(context, rtbVar);
        this.h = ml9Var2;
        ml9Var2.setPadding(ol.M(2.0f), ol.M(2.0f), ol.M(2.0f), ol.M(1.0f));
        ml9Var2.setAllowNewlines(false);
        ml9Var2.setInputType(147457);
        ml9Var2.setListener(new pr9(this));
        ml9Var2.setDelegate(new xv3(this) {
            public final tr9 b;

            {
                this.b = this;
            }

            @Override
            public final void o() {
                byte b = r2;
                tr9 tr9Var = this.b;
                switch (b) {
                    case 0:
                        if (!tr9Var.T && tr9Var.y != null) {
                            tr9Var.K();
                            tr9.b(tr9Var.y.b, tr9Var.f.getText());
                            qr9 qr9Var = tr9Var.E;
                            if (qr9Var != null) {
                                ((hn9) qr9Var).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (tr9Var.y != null) {
                            tr9Var.v();
                            qr9 qr9Var2 = tr9Var.E;
                            if (qr9Var2 != null) {
                                ((hn9) qr9Var2).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ml9Var2.setVisibility(8);
        addView(ml9Var2, sye.e(-1, -2, 51));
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

    public static void b(TL_iv.PageBlock pageBlock, CharSequence charSequence) {
        pageBlock.text = vr9.f(charSequence);
    }

    public static void c(TL_iv.PageBlock pageBlock, String str) {
        TL_iv.textPlain textplain = new TL_iv.textPlain();
        textplain.text = str;
        pageBlock.text = textplain;
    }

    public static void g(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
            if (pageblockblockquote.caption == null) {
                pageblockblockquote.caption = new TL_iv.textEmpty();
            }
        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
            if (pageblockpullquote.caption == null) {
                pageblockpullquote.caption = new TL_iv.textEmpty();
            }
        }
    }

    private String getHint() {
        int i;
        jl0 jl0Var = this.y;
        if (jl0Var != null) {
            TL_iv.PageBlock pageBlock = jl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                if (jl0Var.p) {
                    i = 2131753999;
                } else {
                    i = 2131754015;
                }
                return of6.M0(i, null);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return of6.M0(2131754014, null);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                    return of6.M0(2131754013, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                    return of6.M0(2131754012, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                    return of6.M0(2131754011, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                    return of6.M0(2131754010, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    return of6.M0(2131754004, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    return of6.M0(2131754001, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    return of6.M0(2131754001, null);
                }
                if (jl0Var.q) {
                    return of6.M0(2131754000, null);
                }
            }
        }
        return null;
    }

    public static TL_iv.RichText h(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            return ((TL_iv.pageBlockBlockquote) pageBlock).caption;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return ((TL_iv.pageBlockPullquote) pageBlock).caption;
        }
        return null;
    }

    public static boolean j(ml9 ml9Var, int i, int i2, int i3, int i4) {
        if (ml9Var.length() != 0 || i3 < i || i3 > ml9Var.getWidth() + i || i4 < i2 || i4 > ml9Var.getHeight() + i2) {
            return false;
        }
        return true;
    }

    public static boolean n(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockBlockquote) && !(pageBlock instanceof TL_iv.pageBlockPullquote)) {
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

    public static sr9 q(jl0 jl0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str != null && jl0Var != null) {
            String trim = str.trim();
            int i3 = 2;
            if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
                return new sr9(new TL_iv.pageBlockDivider(), 0, 0);
            }
            String lowerCase = trim.toLowerCase();
            if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
                return new sr9(u(charAt - '0'), jl0Var.c, jl0Var.d);
            }
            if (!lowerCase.equals("/code") && !lowerCase.equals("/pre") && !lowerCase.equals("/preformatted")) {
                if (lowerCase.equals("/footer")) {
                    return new sr9(new TL_iv.pageBlockFooter(), 0, 0);
                }
                if (!lowerCase.equals("/quote") && !lowerCase.equals("/blockquote")) {
                    if (lowerCase.equals("/pullquote")) {
                        TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                        pageblockpullquote.caption = new TL_iv.textEmpty();
                        return new sr9(pageblockpullquote, 0, 0);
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
                                return new sr9(t(i3, i), 0, 0);
                            }
                        }
                        i = 2;
                        return new sr9(t(i3, i), 0, 0);
                    } else {
                        return null;
                    }
                }
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new sr9(pageblockblockquote, 0, 0);
            }
            return new sr9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static sr9 r(jl0 jl0Var, String str) {
        int length;
        boolean z;
        char charAt;
        if (jl0Var != null && str != null && (length = str.length()) >= 2) {
            int i = length - 1;
            if (str.charAt(i) == ' ') {
                TL_iv.PageBlock pageBlock = jl0Var.b;
                boolean z2 = pageBlock instanceof TL_iv.pageBlockParagraph;
                if (!(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6)) {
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
                        return new sr9(u(i2), jl0Var.c, jl0Var.d);
                    }
                    return null;
                } else if (z2) {
                    if (jl0Var.c == 0 && length == 2) {
                        char charAt2 = str.charAt(0);
                        if (charAt2 != '-' && charAt2 != '*' && charAt2 != '+') {
                            if (charAt2 == '|') {
                                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                                pageblockblockquote.caption = new TL_iv.textEmpty();
                                return new sr9(pageblockblockquote, 0, 0);
                            }
                        } else {
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            c(pageblockparagraph, "");
                            return new sr9(pageblockparagraph, 1, 0);
                        }
                    }
                    if (jl0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
                        return s(false);
                    }
                    if (jl0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
                        char charAt3 = str.charAt(1);
                        if (charAt3 == ' ') {
                            return s(false);
                        }
                        if (charAt3 == 'x' || charAt3 == 'X') {
                            return s(true);
                        }
                    }
                    if (jl0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
                        TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                        c(pageblockparagraph2, "");
                        return new sr9(pageblockparagraph2, 1, 1);
                    } else if (jl0Var.c == 0 && length == 4) {
                        char charAt4 = str.charAt(0);
                        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
                            return new sr9(new TL_iv.pageBlockDivider(), 0, 0);
                        }
                        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
                            return new sr9(new TL_iv.pageBlockPreformatted(), 0, 0);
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

    public static sr9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new sr9(pageblockparagraph, 1, 0, true, z);
    }

    public static TL_iv.pageBlockTable t(int i, int i2) {
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.striped = false;
        pageblocktable.title = new TL_iv.textEmpty();
        pageblocktable.rows = new ArrayList<>();
        for (int i3 = 0; i3 < i; i3++) {
            TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
            pagetablerow.cells = new ArrayList<>();
            for (int i4 = 0; i4 < i2; i4++) {
                pagetablerow.cells.add(wob.f());
            }
            pageblocktable.rows.add(pagetablerow);
        }
        return pageblocktable;
    }

    public static TL_iv.PageBlock u(int i) {
        switch (i) {
            case 1:
                return new TL_iv.pageBlockHeading1();
            case 2:
                return new TL_iv.pageBlockHeading2();
            case 3:
                return new TL_iv.pageBlockHeading3();
            case 4:
                return new TL_iv.pageBlockHeading4();
            case 5:
                return new TL_iv.pageBlockHeading5();
            case 6:
                return new TL_iv.pageBlockHeading6();
            default:
                return null;
        }
    }

    public static boolean x(ml9 ml9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = ml9Var.getLayout();
        if (layout != null && ml9Var.length() != 0) {
            int paddingLeft = i3 - (ml9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (ml9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = ol.M(24.0f);
                int max = Math.max(0, (ml9Var.getWidth() - ml9Var.getPaddingLeft()) - ml9Var.getPaddingRight());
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

    public static String y(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return vr9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return vr9.r(pageBlock.text, pageBlock, true);
    }

    public final void A() {
        this.f.P();
    }

    public final void B() {
        Runnable runnable = this.H;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.H = null;
        }
        jl0 jl0Var = this.y;
        if (jl0Var != null) {
            TL_iv.PageBlock pageBlock = jl0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                nm9 nm9Var = new nm9(this, (byte) 1);
                this.H = nm9Var;
                postDelayed(nm9Var, 100L);
                return;
            }
        }
        this.J++;
        Editable text = this.f.getText();
        if (text != null) {
            for (vl2 vl2Var : (vl2[]) text.getSpans(0, text.length(), vl2.class)) {
                text.removeSpan(vl2Var);
            }
        }
        this.I = null;
    }

    public final void C(uk9 uk9Var) {
        if (this.E != null && this.y != null && uk9Var != null) {
            List<String> list = uk9Var.c;
            if (!list.isEmpty()) {
                for (String str : list) {
                    int p = p(str);
                    if (p != 0) {
                        ((hn9) this.E).c(this.y, p);
                        return;
                    }
                    sr9 q = q(this.y, str);
                    if (q == null) {
                        q = r(this.y, ig4.o(str, " "));
                        continue;
                    }
                    if (q != null) {
                        ((hn9) this.E).d(this.y, q.a, q.b, q.c, q.d, q.e);
                        return;
                    }
                }
            }
        }
    }

    public final void D(Editable editable) {
        om[] omVarArr;
        jl0 jl0Var = this.y;
        if (jl0Var != null && xn9.F3(jl0Var.b) && np8.A(editable)) {
            ml9 ml9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = ml9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((ml9Var.getTextSize() * 0.85f) / 1.2f));
            for (px3 px3Var : (px3[]) editable.getSpans(0, editable.length(), px3.class)) {
                px3Var.b = 0.85f;
            }
            for (om omVar : (om[]) editable.getSpans(0, editable.length(), om.class)) {
                omVar.replaceFontMetrics(fontMetricsInt);
                omVar.setSize(max);
            }
        }
    }

    public final void F() {
        qr9 qr9Var;
        int i;
        int i2;
        jl0 jl0Var = this.y;
        if (jl0Var != null && jl0Var.c > 0 && (qr9Var = this.E) != null) {
            int b = ((hn9) qr9Var).b(jl0Var);
            int a = ((hn9) this.E).a(this.y);
            jl0 jl0Var2 = this.y;
            if (jl0Var2.n) {
                if (jl0Var2.l <= 0) {
                    b = 0;
                } else {
                    b = ol.M(((i2 - 1) << 4) + 10);
                }
            }
            jl0 jl0Var3 = this.y;
            if (jl0Var3.o) {
                if (jl0Var3.m <= 0) {
                    a = 0;
                } else {
                    a = ol.M(((i - 1) << 4) + 10);
                }
            }
            if (b != getPaddingTop() || a != getPaddingBottom()) {
                setPadding(getPaddingLeft(), b, getPaddingRight(), a);
            }
        }
    }

    public final void G() {
        jl0 jl0Var = this.y;
        ml9 ml9Var = this.f;
        ml9 ml9Var2 = this.h;
        if (jl0Var != null && n(jl0Var.b) && (ml9Var.length() > 0 || ml9Var2.length() > 0)) {
            if (ml9Var2.getVisibility() != 0) {
                ml9Var2.setVisibility(0);
                requestLayout();
            }
        } else if (ml9Var2.getVisibility() != 8) {
            if (ml9Var2.isFocused()) {
                ml9Var.requestFocus();
            }
            ml9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        ml9 ml9Var = this.f;
        if (ml9Var.getText() != null) {
            Editable text = ml9Var.getText();
            int i2 = -1;
            if (m() && ((TL_iv.pageBlockBlockquote) this.y.b).collapsed && (layout = ml9Var.getLayout()) != null && layout.getLineCount() > 3 && (lineStart = layout.getLineStart(3)) < (i = text.length())) {
                i2 = lineStart;
            } else {
                i = -1;
            }
            if (i2 == this.R && i == this.S) {
                return;
            }
            this.T = true;
            try {
                gl glVar = this.Q;
                if (glVar != null) {
                    text.removeSpan(glVar);
                }
                if (i2 >= 0) {
                    gl glVar2 = this.Q;
                    if (glVar2 == null) {
                        glVar2 = new gl(this, (byte) 2);
                        this.Q = glVar2;
                    }
                    text.setSpan(glVar2, i2, i, 33);
                }
                this.T = false;
                this.R = i2;
                this.S = i;
            } catch (Throwable th) {
                this.T = false;
                throw th;
            }
        }
    }

    public final void I() {
        this.f.updateColors();
        ml9 ml9Var = this.h;
        if (ml9Var != null) {
            ml9Var.updateColors();
        }
        int i = wtb.G6;
        rtb rtbVar = this.a;
        this.d.setTextColor(wtb.v0(i, rtbVar));
        if (this.L != null) {
            int v0 = wtb.v0(wtb.Fi, rtbVar);
            Drawable drawable = this.L;
            if (drawable != this.U || v0 != this.V) {
                this.U = drawable;
                this.V = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
        }
        jg9 jg9Var = this.K;
        if (jg9Var != null) {
            k4f.a(jg9Var, rtbVar);
        }
    }

    public final void J(TL_iv.PageBlock pageBlock, boolean z) {
        float f;
        boolean z2 = pageBlock instanceof TL_iv.pageBlockPreformatted;
        LinearLayout linearLayout = this.s;
        if (!z2) {
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        if (linearLayout != null && z) {
            ol.C2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = wtb.i6;
            uub.R(linearLayout3, wtb.Y(wtb.v0(i, this.a), ol.M(3.0f), ol.M(3.0f)), null, uub.M(i), this.a);
            this.s.setPadding(ol.M(6.0f), ol.M(2.0f), ol.M(2.0f), ol.M(2.0f));
            addView(this.s, sye.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, sye.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(2131230876);
            this.s.addView(this.x, sye.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            cs8 cs8Var = cm2.a;
            synchronized (cs8Var.a) {
                if (!cs8Var.f) {
                    cs8Var.b.execute(new xr8(cs8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new lr9(this, (byte) 1));
            this.s.setOnLongClickListener(new Object());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = wtb.G6;
        int v0 = wtb.v0(i2, this.a);
        float f2 = 0.75f;
        if (TextUtils.isEmpty(str)) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        wtb.p1(f, v0);
        if (TextUtils.isEmpty(str)) {
            f2 = 0.5f;
        }
        qub K = uub.K(f2, i2);
        ImageView imageView2 = this.x;
        rtb rtbVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f3 = K.d;
        int P = uub.P(i3, -1, 2, f3, rtbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        uub.N(imageView2, 5, i3, -1, 2, f3, rtbVar, P, porterDuffColorFilter).h = mode;
        uub.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(of6.M0(2131754002, null));
        } else {
            textView2.setText(p87.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        Typeface typeface;
        jl0 jl0Var = this.y;
        boolean z = false;
        if (jl0Var != null && jl0Var.d > 0) {
            ml9 ml9Var = this.f;
            if (ml9Var.length() > 0 && (ml9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        if (z) {
            typeface = ol.o();
        } else {
            typeface = null;
        }
        this.d.setTypeface(typeface);
        jl0 jl0Var2 = this.y;
        if (jl0Var2 != null && jl0Var2.d > 0) {
            a(jl0Var2);
        }
    }

    public final void a(jl0 jl0Var) {
        int i;
        int e;
        int i2;
        jl0 jl0Var2;
        int i3;
        String l;
        int i4 = jl0Var.c;
        xv8 xv8Var = this.e;
        t8 t8Var = this.d;
        View view = this.c;
        if (i4 <= 0) {
            view.setVisibility(8);
            t8Var.setVisibility(8);
            xv8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = ol.M(24.0f) * (i4 - 1);
        view.setLayoutParams(layoutParams);
        if (i4 > 1) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (jl0Var.e) {
            t8Var.setVisibility(8);
            xv8Var.setVisibility(0);
            ((CheckBoxBase) xv8Var.b).f(-1, jl0Var.f, false);
            return;
        }
        xv8Var.setVisibility(8);
        t8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) t8Var.getLayoutParams();
        if (jl0Var.d == 0) {
            e = ol.M(18.0f);
        } else {
            qr9 qr9Var = this.E;
            if (qr9Var != null) {
                TextPaint paint = t8Var.getPaint();
                ArrayList arrayList = ((hn9) qr9Var).a.t3;
                int indexOf = arrayList.indexOf(jl0Var);
                if (indexOf >= 0 && (i2 = jl0Var.c) > 0 && jl0Var.d > 0) {
                    int i5 = indexOf;
                    while (i5 > 0) {
                        jl0 jl0Var3 = (jl0) arrayList.get(i5 - 1);
                        int i6 = jl0Var3.c;
                        if (i6 < i2 || (i6 == i2 && jl0Var3.d <= 0)) {
                            break;
                        }
                        i5--;
                    }
                    int i7 = indexOf + 1;
                    while (i7 < arrayList.size() && (i3 = (jl0Var2 = (jl0) arrayList.get(i7)).c) >= i2 && (i3 != i2 || jl0Var2.d > 0)) {
                        i7++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(ol.o());
                    float f = 0.0f;
                    while (i5 < i7) {
                        jl0 jl0Var4 = (jl0) arrayList.get(i5);
                        if (jl0Var4.c == i2 && jl0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(jl0Var4.d + "."));
                        }
                        i5++;
                    }
                    e = my6.e(10.0f, (int) Math.ceil(f), ol.M(28.0f));
                } else {
                    e = my6.e(10.0f, (int) Math.ceil(paint.measureText(cn9.l(new StringBuilder(), jl0Var.d, "."))), ol.M(28.0f));
                }
            } else {
                int M = ol.M(28.0f);
                TextPaint paint3 = t8Var.getPaint();
                e = my6.e(10.0f, (int) Math.ceil(paint3.measureText(jl0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            t8Var.setLayoutParams(layoutParams2);
        }
        if (jl0Var.d == 0) {
            l = "";
        } else {
            l = cn9.l(new StringBuilder(), jl0Var.d, ".");
        }
        t8Var.setText(l);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Fi));
    }

    public final void d(defpackage.jl0 r27, defpackage.qr9 r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tr9.d(jl0, qr9, boolean):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tr9.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (i() && this.M != null) {
            boolean contains = this.N.contains(motionEvent.getX(), motionEvent.getY());
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3 && this.O) {
                            this.O = false;
                            this.M.d(false);
                            return true;
                        }
                    } else if (this.O) {
                        this.M.d(contains);
                        return true;
                    }
                } else if (this.O) {
                    this.O = false;
                    this.M.d(false);
                    if (contains && m()) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) this.y.b;
                        pageblockblockquote.collapsed = !pageblockblockquote.collapsed;
                        H();
                        invalidate();
                        qr9 qr9Var = this.E;
                        if (qr9Var != null) {
                            xn9 xn9Var = ((hn9) qr9Var).a;
                            km9 km9Var = xn9Var.R3;
                            if (km9Var != null) {
                                km9Var.g();
                            }
                            xn9Var.p3.onContentChanged();
                        }
                    }
                    return true;
                }
            } else if (contains) {
                this.O = true;
                this.M.d(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final int e(int i, int i2) {
        Layout layout;
        re4 re4Var;
        int M;
        boolean z;
        if (i()) {
            ml9 ml9Var = this.h;
            if (ml9Var.getVisibility() == 0 && (layout = ml9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.M == null) {
                    this.M = new re4(this);
                }
                boolean z2 = true;
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + ml9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + ml9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + ml9Var.getPaddingTop() + measuredHeight;
                int M2 = ol.M(3.333f);
                this.M.getClass();
                float x = my6.x(16.0f, i, M2) - ((ol.M(23.66f) + re4Var.a) + (ol.M(3.333f) << 1));
                this.M.getClass();
                int i3 = i2 - M2;
                float M3 = i3 - ol.M(17.66f);
                float f = i3;
                if (lineRight > x) {
                    z = true;
                } else {
                    z = false;
                }
                if (lineBottom <= M3 || lineTop >= f) {
                    z2 = false;
                }
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + ol.M(4.0f)) + M) + M2) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        jl0 jl0Var = this.y;
        if (jl0Var != null) {
            g(jl0Var.b);
        }
        ml9 ml9Var = this.h;
        if (ml9Var.getVisibility() != 0) {
            ml9Var.setVisibility(0);
            requestLayout();
        }
        ml9Var.P();
        ml9Var.setSelection(ml9Var.length());
    }

    public ml9 getAuthorEditText() {
        return this.h;
    }

    public ml9 getEditText() {
        return this.f;
    }

    public jl0 getRow() {
        return this.y;
    }

    public cp4 getStyleDelegate() {
        return this.f;
    }

    public final boolean i() {
        Layout layout;
        if (!m() || (layout = this.f.getLayout()) == null || layout.getLineCount() <= 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void k(ArrayList arrayList) {
        Layout layout;
        ml9 ml9Var = this.f;
        Layout layout2 = ml9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new vq9(layout2, ml9Var.getPaddingLeft() + ml9Var.getLeft() + linearLayout.getLeft(), ml9Var.getPaddingTop() + ml9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        ml9 ml9Var2 = this.h;
        if (ml9Var2.getVisibility() == 0 && (layout = ml9Var2.getLayout()) != null) {
            arrayList.add(new vq9(layout, ml9Var2.getPaddingLeft() + ml9Var2.getLeft(), ml9Var2.getPaddingTop() + ml9Var2.getTop(), (byte) 2));
        }
    }

    public final boolean l() {
        if (this.h.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        jl0 jl0Var = this.y;
        if (jl0Var != null && (jl0Var.b instanceof TL_iv.pageBlockBlockquote)) {
            return true;
        }
        return false;
    }

    public final void o(boolean z) {
        qr9 qr9Var;
        this.f.setHint(getHint());
        if (!z && (qr9Var = this.E) != null) {
            ((hn9) qr9Var).a.p3.b(this, null);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        ml9 ml9Var = this.h;
        if (ml9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        ml9Var.layout(paddingLeft, measuredHeight, ml9Var.getMeasuredWidth() + paddingLeft, ml9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        ml9 ml9Var = this.h;
        if (ml9Var.getVisibility() == 8) {
            this.P = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        ml9Var.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
        int measuredHeight = linearLayout.getMeasuredHeight() + getPaddingTop();
        int paddingBottom = getPaddingBottom() + ml9Var.getMeasuredHeight() + measuredHeight;
        int e = e(size, paddingBottom);
        this.P = e;
        setMeasuredDimension(size, paddingBottom + e);
    }

    public void setLocked(boolean z) {
        this.f.setLocked(z);
        this.h.setLocked(z);
    }

    public void setShowCommandBackground(boolean z) {
        if (this.W == z) {
            return;
        }
        this.W = z;
        invalidate();
    }

    @Override
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof dm9) {
                ((dm9) getBackground()).a(wtb.v0(wtb.d6, this.a));
                invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void v() {
        jl0 jl0Var = this.y;
        if (jl0Var != null && n(jl0Var.b)) {
            TL_iv.PageBlock pageBlock = this.y.b;
            TL_iv.RichText f = vr9.f(this.h.getText());
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                ((TL_iv.pageBlockBlockquote) pageBlock).caption = f;
            } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                ((TL_iv.pageBlockPullquote) pageBlock).caption = f;
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable)) {
            re4 re4Var = this.M;
            if (re4Var != null) {
                if (drawable != ((tn) re4Var.e) && drawable != ((x69) re4Var.f)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void w() {
        jl0 jl0Var = this.y;
        if (jl0Var != null) {
            b(jl0Var.b, this.f.getText());
        }
    }
}
