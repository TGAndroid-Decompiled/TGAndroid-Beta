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
public final class p3a extends FrameLayout implements hrd, ppd {
    public m3a H;
    public boolean I;
    public boolean J;
    public ly9 K;
    public String L;
    public int M;
    public ms9 N;
    public Drawable O;
    public jk4 P;
    public final RectF Q;
    public boolean R;
    public int S;
    public sm T;
    public int U;
    public int V;
    public boolean W;
    public final krd a;
    public Drawable a0;
    public final LinearLayout b;
    public int b0;
    public final View c;
    public boolean c0;
    public final w8 d;
    public final Paint d0;
    public final u79 e;
    public final ix9 f;
    public final ix9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public jn0 y;

    public p3a(Context context, krd krdVar) {
        super(context);
        this.r = new ArrayList();
        this.Q = new RectF();
        this.U = -1;
        this.V = -1;
        this.d0 = new Paint(1);
        this.a = krdVar;
        setPadding(an.M(16.0f), an.M(5.0f), an.M(16.0f), an.M(4.66f));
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
        w8Var.setPaddingRelative(an.M(6.0f), 0, 0, 0);
        w8Var.setSingleLine(true);
        w8Var.setIncludeFontPadding(false);
        w8Var.setTextSize(1, 16.0f);
        linearLayout.addView(w8Var, tzg.o(18, -2));
        u79 u79Var = new u79(context, krdVar);
        this.e = u79Var;
        u79Var.setVisibility(8);
        u79Var.setOnClickListener(new h3a(this, (byte) 0));
        linearLayout.addView(u79Var, tzg.o(18, -2));
        ix9 ix9Var = new ix9(context, krdVar);
        this.f = ix9Var;
        ix9Var.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        ix9Var.setListener(new k3a(this));
        ix9Var.setDelegate(new m04(this) {
            public final p3a b;

            {
                this.b = this;
            }

            @Override
            public final void h() {
                byte b = r2;
                p3a p3aVar = this.b;
                switch (b) {
                    case 0:
                        if (!p3aVar.W && p3aVar.y != null) {
                            p3aVar.K();
                            p3a.b(p3aVar.y.b, p3aVar.f.getText());
                            m3a m3aVar = p3aVar.H;
                            if (m3aVar != null) {
                                ((ez9) m3aVar).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (p3aVar.y != null) {
                            p3aVar.v();
                            m3a m3aVar2 = p3aVar.H;
                            if (m3aVar2 != null) {
                                ((ez9) m3aVar2).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ix9Var.setOnFocusChangeListener(new lv0(this, (byte) 17));
        linearLayout.addView(ix9Var, tzg.l(1.0f, 0, -2));
        addView(linearLayout, tzg.e(-1, -2, 51));
        ix9 ix9Var2 = new ix9(context, krdVar);
        this.h = ix9Var2;
        ix9Var2.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(1.0f));
        ix9Var2.setAllowNewlines(false);
        ix9Var2.setInputType(147457);
        ix9Var2.setListener(new l3a(this));
        ix9Var2.setDelegate(new m04(this) {
            public final p3a b;

            {
                this.b = this;
            }

            @Override
            public final void h() {
                byte b = r2;
                p3a p3aVar = this.b;
                switch (b) {
                    case 0:
                        if (!p3aVar.W && p3aVar.y != null) {
                            p3aVar.K();
                            p3a.b(p3aVar.y.b, p3aVar.f.getText());
                            m3a m3aVar = p3aVar.H;
                            if (m3aVar != null) {
                                ((ez9) m3aVar).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (p3aVar.y != null) {
                            p3aVar.v();
                            m3a m3aVar2 = p3aVar.H;
                            if (m3aVar2 != null) {
                                ((ez9) m3aVar2).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ix9Var2.setVisibility(8);
        addView(ix9Var2, tzg.e(-1, -2, 51));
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
        pageBlock.text = r3a.f(charSequence);
    }

    public static void c(TL_iv.PageBlock pageBlock, String str) {
        TL_iv.textPlain textplain = new TL_iv.textPlain();
        textplain.text = str;
        pageBlock.text = textplain;
    }

    private String getHint() {
        int i;
        jn0 jn0Var = this.y;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                if (jn0Var.p) {
                    i = 2131753967;
                } else {
                    i = 2131753983;
                }
                return qo6.M0(i, null);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return qo6.M0(2131753982, null);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                    return qo6.M0(2131753981, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                    return qo6.M0(2131753980, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                    return qo6.M0(2131753979, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                    return qo6.M0(2131753978, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    return qo6.M0(2131753972, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    return qo6.M0(2131753969, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    return qo6.M0(2131753969, null);
                }
                if (jn0Var.q) {
                    return qo6.M0(2131753968, null);
                }
            }
        }
        return null;
    }

    public static void h(TL_iv.PageBlock pageBlock) {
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

    public static TL_iv.RichText i(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            return ((TL_iv.pageBlockBlockquote) pageBlock).caption;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return ((TL_iv.pageBlockPullquote) pageBlock).caption;
        }
        return null;
    }

    public static boolean k(ix9 ix9Var, int i, int i2, int i3, int i4) {
        if (ix9Var.length() != 0 || i3 < i || i3 > ix9Var.getWidth() + i || i4 < i2 || i4 > ix9Var.getHeight() + i2) {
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

    public static o3a q(jn0 jn0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str != null && jn0Var != null) {
            String trim = str.trim();
            int i3 = 2;
            if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
                return new o3a(new TL_iv.pageBlockDivider(), 0, 0);
            }
            String lowerCase = trim.toLowerCase();
            if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
                return new o3a(u(charAt - '0'), jn0Var.c, jn0Var.d);
            }
            if (!lowerCase.equals("/code") && !lowerCase.equals("/pre") && !lowerCase.equals("/preformatted")) {
                if (lowerCase.equals("/footer")) {
                    return new o3a(new TL_iv.pageBlockFooter(), 0, 0);
                }
                if (!lowerCase.equals("/quote") && !lowerCase.equals("/blockquote")) {
                    if (lowerCase.equals("/pullquote")) {
                        TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                        pageblockpullquote.caption = new TL_iv.textEmpty();
                        return new o3a(pageblockpullquote, 0, 0);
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
                                return new o3a(t(i3, i), 0, 0);
                            }
                        }
                        i = 2;
                        return new o3a(t(i3, i), 0, 0);
                    } else {
                        return null;
                    }
                }
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new o3a(pageblockblockquote, 0, 0);
            }
            return new o3a(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static o3a r(jn0 jn0Var, String str) {
        int length;
        boolean z;
        char charAt;
        if (jn0Var != null && str != null && (length = str.length()) >= 2) {
            int i = length - 1;
            if (str.charAt(i) == ' ') {
                TL_iv.PageBlock pageBlock = jn0Var.b;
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
                        return new o3a(u(i2), jn0Var.c, jn0Var.d);
                    }
                    return null;
                } else if (z2) {
                    if (jn0Var.c == 0 && length == 2) {
                        char charAt2 = str.charAt(0);
                        if (charAt2 != '-' && charAt2 != '*' && charAt2 != '+') {
                            if (charAt2 == '|') {
                                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                                pageblockblockquote.caption = new TL_iv.textEmpty();
                                return new o3a(pageblockblockquote, 0, 0);
                            }
                        } else {
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            c(pageblockparagraph, "");
                            return new o3a(pageblockparagraph, 1, 0);
                        }
                    }
                    if (jn0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
                        return s(false);
                    }
                    if (jn0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
                        char charAt3 = str.charAt(1);
                        if (charAt3 == ' ') {
                            return s(false);
                        }
                        if (charAt3 == 'x' || charAt3 == 'X') {
                            return s(true);
                        }
                    }
                    if (jn0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
                        TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                        c(pageblockparagraph2, "");
                        return new o3a(pageblockparagraph2, 1, 1);
                    } else if (jn0Var.c == 0 && length == 4) {
                        char charAt4 = str.charAt(0);
                        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
                            return new o3a(new TL_iv.pageBlockDivider(), 0, 0);
                        }
                        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
                            return new o3a(new TL_iv.pageBlockPreformatted(), 0, 0);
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

    public static o3a s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new o3a(pageblockparagraph, 1, 0, true, z);
    }

    public static TL_iv.pageBlockTable t(int i, int i2) {
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.striped = false;
        pageblocktable.title = new TL_iv.textEmpty();
        pageblocktable.rows = new ArrayList<>();
        for (int i3 = 0; i3 < i; i3++) {
            l6c l6cVar = new l6c();
            l6cVar.cells = new ArrayList<>();
            for (int i4 = 0; i4 < i2; i4++) {
                l6cVar.cells.add(qmd.f());
            }
            pageblocktable.rows.add(l6cVar);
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

    public static boolean x(ix9 ix9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = ix9Var.getLayout();
        if (layout != null && ix9Var.length() != 0) {
            int paddingLeft = i3 - (ix9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (ix9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = an.M(24.0f);
                int max = Math.max(0, (ix9Var.getWidth() - ix9Var.getPaddingLeft()) - ix9Var.getPaddingRight());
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
        return r3a.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return r3a.r(pageBlock.text, pageBlock, true);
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
        jn0 jn0Var = this.y;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                ly9 ly9Var = new ly9(this, (byte) 1);
                this.K = ly9Var;
                postDelayed(ly9Var, 100L);
                return;
            }
        }
        this.M++;
        Editable text = this.f.getText();
        if (text != null) {
            for (no2 no2Var : (no2[]) text.getSpans(0, text.length(), no2.class)) {
                text.removeSpan(no2Var);
            }
        }
        this.L = null;
    }

    public final void C(qw9 qw9Var) {
        if (this.H != null && this.y != null && qw9Var != null) {
            List<String> list = qw9Var.c;
            if (!list.isEmpty()) {
                for (String str : list) {
                    int p = p(str);
                    if (p != 0) {
                        ((ez9) this.H).c(this.y, p);
                        return;
                    }
                    o3a q = q(this.y, str);
                    if (q == null) {
                        q = r(this.y, kl4.q(str, " "));
                        continue;
                    }
                    if (q != null) {
                        ((ez9) this.H).d(this.y, q.a, q.b, q.c, q.d, q.e);
                        return;
                    }
                }
            }
        }
    }

    public final void D(Editable editable) {
        ao[] aoVarArr;
        jn0 jn0Var = this.y;
        if (jn0Var != null && uz9.H3(jn0Var.b) && g19.B(editable)) {
            ix9 ix9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = ix9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((ix9Var.getTextSize() * 0.85f) / 1.2f));
            for (m24 m24Var : (m24[]) editable.getSpans(0, editable.length(), m24.class)) {
                m24Var.b = 0.85f;
            }
            for (ao aoVar : (ao[]) editable.getSpans(0, editable.length(), ao.class)) {
                aoVar.replaceFontMetrics(fontMetricsInt);
                aoVar.setSize(max);
            }
        }
    }

    public final void F() {
        m3a m3aVar;
        int i;
        int i2;
        jn0 jn0Var = this.y;
        if (jn0Var != null && jn0Var.c > 0 && (m3aVar = this.H) != null) {
            int b = ((ez9) m3aVar).b(jn0Var);
            int a = ((ez9) this.H).a(this.y);
            jn0 jn0Var2 = this.y;
            if (jn0Var2.n) {
                if (jn0Var2.l <= 0) {
                    b = 0;
                } else {
                    b = an.M(((i2 - 1) << 4) + 10);
                }
            }
            jn0 jn0Var3 = this.y;
            if (jn0Var3.o) {
                if (jn0Var3.m <= 0) {
                    a = 0;
                } else {
                    a = an.M(((i - 1) << 4) + 10);
                }
            }
            if (b != getPaddingTop() || a != getPaddingBottom()) {
                setPadding(getPaddingLeft(), b, getPaddingRight(), a);
            }
        }
    }

    public final void G() {
        jn0 jn0Var = this.y;
        ix9 ix9Var = this.f;
        ix9 ix9Var2 = this.h;
        if (jn0Var != null && n(jn0Var.b) && (ix9Var.length() > 0 || ix9Var2.length() > 0)) {
            if (ix9Var2.getVisibility() != 0) {
                ix9Var2.setVisibility(0);
                requestLayout();
            }
        } else if (ix9Var2.getVisibility() != 8) {
            if (ix9Var2.isFocused()) {
                ix9Var.requestFocus();
            }
            ix9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        ix9 ix9Var = this.f;
        if (ix9Var.getText() != null) {
            Editable text = ix9Var.getText();
            int i2 = -1;
            if (m() && ((TL_iv.pageBlockBlockquote) this.y.b).collapsed && (layout = ix9Var.getLayout()) != null && layout.getLineCount() > 3 && (lineStart = layout.getLineStart(3)) < (i = text.length())) {
                i2 = lineStart;
            } else {
                i = -1;
            }
            if (i2 == this.U && i == this.V) {
                return;
            }
            this.W = true;
            try {
                sm smVar = this.T;
                if (smVar != null) {
                    text.removeSpan(smVar);
                }
                if (i2 >= 0) {
                    sm smVar2 = this.T;
                    if (smVar2 == null) {
                        smVar2 = new sm(this, (byte) 2);
                        this.T = smVar2;
                    }
                    text.setSpan(smVar2, i2, i, 33);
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
        ix9 ix9Var = this.h;
        if (ix9Var != null) {
            ix9Var.updateColors();
        }
        int i = ord.A6;
        krd krdVar = this.a;
        this.d.setTextColor(ord.u0(i, krdVar));
        if (this.O != null) {
            int u0 = ord.u0(ord.xi, krdVar);
            Drawable drawable = this.O;
            if (drawable != this.a0 || u0 != this.b0) {
                this.a0 = drawable;
                this.b0 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        ms9 ms9Var = this.N;
        if (ms9Var != null) {
            r5h.a(ms9Var, krdVar);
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
            an.F2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = ord.c6;
            qsd.R(linearLayout3, ord.W(ord.u0(i, this.a), an.M(3.0f), an.M(3.0f)), null, qsd.M(i), this.a);
            this.s.setPadding(an.M(6.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
            addView(this.s, tzg.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, tzg.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(2131230877);
            this.s.addView(this.x, tzg.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            x39 x39Var = uo2.a;
            synchronized (x39Var.a) {
                if (!x39Var.f) {
                    x39Var.b.execute(new s39(x39Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new h3a(this, (byte) 1));
            this.s.setOnLongClickListener(new Object());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = ord.A6;
        int u0 = ord.u0(i2, this.a);
        float f2 = 0.75f;
        if (TextUtils.isEmpty(str)) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        ord.q1(f, u0);
        if (TextUtils.isEmpty(str)) {
            f2 = 0.5f;
        }
        msd K = qsd.K(f2, i2);
        ImageView imageView2 = this.x;
        krd krdVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f3 = K.d;
        int P = qsd.P(i3, -1, 2, f3, krdVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        qsd.N(imageView2, 5, i3, -1, 2, f3, krdVar, P, porterDuffColorFilter).h = mode;
        qsd.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(qo6.M0(2131753970, null));
        } else {
            textView2.setText(sh7.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        Typeface typeface;
        jn0 jn0Var = this.y;
        boolean z = false;
        if (jn0Var != null && jn0Var.d > 0) {
            ix9 ix9Var = this.f;
            if (ix9Var.length() > 0 && (ix9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        if (z) {
            typeface = an.o();
        } else {
            typeface = null;
        }
        this.d.setTypeface(typeface);
        jn0 jn0Var2 = this.y;
        if (jn0Var2 != null && jn0Var2.d > 0) {
            a(jn0Var2);
        }
    }

    public final void a(jn0 jn0Var) {
        int i;
        int d;
        int i2;
        jn0 jn0Var2;
        int i3;
        String j;
        int i4 = jn0Var.c;
        u79 u79Var = this.e;
        w8 w8Var = this.d;
        View view = this.c;
        if (i4 <= 0) {
            view.setVisibility(8);
            w8Var.setVisibility(8);
            u79Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = an.M(24.0f) * (i4 - 1);
        view.setLayoutParams(layoutParams);
        if (i4 > 1) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (jn0Var.e) {
            w8Var.setVisibility(8);
            u79Var.setVisibility(0);
            ((CheckBoxBase) u79Var.b).f(-1, jn0Var.f, false);
            return;
        }
        u79Var.setVisibility(8);
        w8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) w8Var.getLayoutParams();
        if (jn0Var.d == 0) {
            d = an.M(18.0f);
        } else {
            m3a m3aVar = this.H;
            if (m3aVar != null) {
                TextPaint paint = w8Var.getPaint();
                ArrayList arrayList = ((ez9) m3aVar).a.w3;
                int indexOf = arrayList.indexOf(jn0Var);
                if (indexOf >= 0 && (i2 = jn0Var.c) > 0 && jn0Var.d > 0) {
                    int i5 = indexOf;
                    while (i5 > 0) {
                        jn0 jn0Var3 = (jn0) arrayList.get(i5 - 1);
                        int i6 = jn0Var3.c;
                        if (i6 < i2 || (i6 == i2 && jn0Var3.d <= 0)) {
                            break;
                        }
                        i5--;
                    }
                    int i7 = indexOf + 1;
                    while (i7 < arrayList.size() && (i3 = (jn0Var2 = (jn0) arrayList.get(i7)).c) >= i2 && (i3 != i2 || jn0Var2.d > 0)) {
                        i7++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(an.o());
                    float f = 0.0f;
                    while (i5 < i7) {
                        jn0 jn0Var4 = (jn0) arrayList.get(i5);
                        if (jn0Var4.c == i2 && jn0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(jn0Var4.d + "."));
                        }
                        i5++;
                    }
                    d = qz6.d(10.0f, (int) Math.ceil(f), an.M(28.0f));
                } else {
                    d = qz6.d(10.0f, (int) Math.ceil(paint.measureText(ayb.j(new StringBuilder(), jn0Var.d, "."))), an.M(28.0f));
                }
            } else {
                int M = an.M(28.0f);
                TextPaint paint3 = w8Var.getPaint();
                d = qz6.d(10.0f, (int) Math.ceil(paint3.measureText(jn0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != d) {
            layoutParams2.width = d;
            w8Var.setLayoutParams(layoutParams2);
        }
        if (jn0Var.d == 0) {
            j = "";
        } else {
            j = ayb.j(new StringBuilder(), jn0Var.d, ".");
        }
        w8Var.setText(j);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.xi));
    }

    public final void d(defpackage.jn0 r27, defpackage.m3a r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p3a.d(jn0, m3a, boolean):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p3a.dispatchDraw(android.graphics.Canvas):void");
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
                        TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) this.y.b;
                        pageblockblockquote.collapsed = !pageblockblockquote.collapsed;
                        H();
                        invalidate();
                        m3a m3aVar = this.H;
                        if (m3aVar != null) {
                            uz9 uz9Var = ((ez9) m3aVar).a;
                            iy9 iy9Var = uz9Var.U3;
                            if (iy9Var != null) {
                                iy9Var.g();
                            }
                            uz9Var.s3.onContentChanged();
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
        jk4 jk4Var;
        int M;
        boolean z;
        if (j()) {
            ix9 ix9Var = this.h;
            if (ix9Var.getVisibility() == 0 && (layout = ix9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.P == null) {
                    this.P = new jk4(this);
                }
                boolean z2 = true;
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + ix9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + ix9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + ix9Var.getPaddingTop() + measuredHeight;
                int M2 = an.M(3.333f);
                this.P.getClass();
                float z3 = qz6.z(16.0f, i, M2) - ((an.M(23.66f) + jk4Var.a) + (an.M(3.333f) << 1));
                this.P.getClass();
                int i3 = i2 - M2;
                float M3 = i3 - an.M(17.66f);
                float f = i3;
                if (lineRight > z3) {
                    z = true;
                } else {
                    z = false;
                }
                if (lineBottom <= M3 || lineTop >= f) {
                    z2 = false;
                }
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + an.M(4.0f)) + M) + M2) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        jn0 jn0Var = this.y;
        if (jn0Var != null) {
            h(jn0Var.b);
        }
        ix9 ix9Var = this.h;
        if (ix9Var.getVisibility() != 0) {
            ix9Var.setVisibility(0);
            requestLayout();
        }
        ix9Var.P();
        ix9Var.setSelection(ix9Var.length());
    }

    @Override
    public final void g(ArrayList arrayList) {
        Layout layout;
        ix9 ix9Var = this.f;
        Layout layout2 = ix9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new r2a(layout2, ix9Var.getPaddingLeft() + ix9Var.getLeft() + linearLayout.getLeft(), ix9Var.getPaddingTop() + ix9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        ix9 ix9Var2 = this.h;
        if (ix9Var2.getVisibility() == 0 && (layout = ix9Var2.getLayout()) != null) {
            arrayList.add(new r2a(layout, ix9Var2.getPaddingLeft() + ix9Var2.getLeft(), ix9Var2.getPaddingTop() + ix9Var2.getTop(), (byte) 2));
        }
    }

    public ix9 getAuthorEditText() {
        return this.h;
    }

    public ix9 getEditText() {
        return this.f;
    }

    public jn0 getRow() {
        return this.y;
    }

    public av4 getStyleDelegate() {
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
        jn0 jn0Var = this.y;
        if (jn0Var != null && (jn0Var.b instanceof TL_iv.pageBlockBlockquote)) {
            return true;
        }
        return false;
    }

    public final void o(boolean z) {
        m3a m3aVar;
        this.f.setHint(getHint());
        if (!z && (m3aVar = this.H) != null) {
            ((ez9) m3aVar).a.s3.q(this, null);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        ix9 ix9Var = this.h;
        if (ix9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        ix9Var.layout(paddingLeft, measuredHeight, ix9Var.getMeasuredWidth() + paddingLeft, ix9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        ix9 ix9Var = this.h;
        if (ix9Var.getVisibility() == 8) {
            this.S = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        ix9Var.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
        int measuredHeight = linearLayout.getMeasuredHeight() + getPaddingTop();
        int paddingBottom = getPaddingBottom() + ix9Var.getMeasuredHeight() + measuredHeight;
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
            if (getBackground() instanceof by9) {
                ((by9) getBackground()).a(ord.u0(ord.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void v() {
        jn0 jn0Var = this.y;
        if (jn0Var != null && n(jn0Var.b)) {
            TL_iv.PageBlock pageBlock = this.y.b;
            TL_iv.RichText f = r3a.f(this.h.getText());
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
            jk4 jk4Var = this.P;
            if (jk4Var != null) {
                if (drawable != ((hp) jk4Var.e) && drawable != ((dj9) jk4Var.f)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void w() {
        jn0 jn0Var = this.y;
        if (jn0Var != null) {
            b(jn0Var.b, this.f.getText());
        }
    }
}
