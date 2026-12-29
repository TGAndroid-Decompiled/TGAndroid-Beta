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
public final class bw9 extends FrameLayout implements rle, xje {
    public yv9 H;
    public boolean I;
    public boolean J;
    public xq9 K;
    public String L;
    public int M;
    public al9 N;
    public Drawable O;
    public rg4 P;
    public final RectF Q;
    public boolean R;
    public int S;
    public fm T;
    public int U;
    public int V;
    public boolean W;
    public final ule a;
    public Drawable a0;
    public final LinearLayout b;
    public int b0;
    public final View c;
    public boolean c0;
    public final u8 d;
    public final Paint d0;
    public final vv8 e;
    public final wp9 f;
    public final wp9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public nm0 y;

    public bw9(Context context, ule uleVar) {
        super(context);
        this.r = new ArrayList();
        this.Q = new RectF();
        this.U = -1;
        this.V = -1;
        this.d0 = new Paint(1);
        this.a = uleVar;
        setPadding(nm.M(16.0f), nm.M(5.0f), nm.M(16.0f), nm.M(4.66f));
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        View view = new View(context);
        this.c = view;
        linearLayout.addView(view, new LinearLayout.LayoutParams(0, -2));
        u8 u8Var = new u8(this, context);
        this.d = u8Var;
        u8Var.setGravity(8388627);
        u8Var.setPaddingRelative(nm.M(6.0f), 0, 0, 0);
        u8Var.setSingleLine(true);
        u8Var.setIncludeFontPadding(false);
        u8Var.setTextSize(1, 16.0f);
        linearLayout.addView(u8Var, euh.o(18, -2));
        vv8 vv8Var = new vv8(context, uleVar);
        this.e = vv8Var;
        vv8Var.setVisibility(8);
        vv8Var.setOnClickListener(new tv9(this, (byte) 0));
        linearLayout.addView(vv8Var, euh.o(18, -2));
        wp9 wp9Var = new wp9(context, uleVar);
        this.f = wp9Var;
        wp9Var.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        wp9Var.setListener(new wv9(this));
        wp9Var.setDelegate(new mx3(this) {
            public final bw9 b;

            {
                this.b = this;
            }

            @Override
            public final void l() {
                byte b = r2;
                bw9 bw9Var = this.b;
                switch (b) {
                    case 0:
                        if (!bw9Var.W && bw9Var.y != null) {
                            bw9Var.K();
                            bw9.b(bw9Var.y.b, bw9Var.f.getText());
                            yv9 yv9Var = bw9Var.H;
                            if (yv9Var != null) {
                                ((pr9) yv9Var).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (bw9Var.y != null) {
                            bw9Var.v();
                            yv9 yv9Var2 = bw9Var.H;
                            if (yv9Var2 != null) {
                                ((pr9) yv9Var2).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        wp9Var.setOnFocusChangeListener(new lu0(this, (byte) 17));
        linearLayout.addView(wp9Var, euh.l(1.0f, 0, -2));
        addView(linearLayout, euh.e(-1, -2, 51));
        wp9 wp9Var2 = new wp9(context, uleVar);
        this.h = wp9Var2;
        wp9Var2.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(1.0f));
        wp9Var2.setAllowNewlines(false);
        wp9Var2.setInputType(147457);
        wp9Var2.setListener(new xv9(this));
        wp9Var2.setDelegate(new mx3(this) {
            public final bw9 b;

            {
                this.b = this;
            }

            @Override
            public final void l() {
                byte b = r2;
                bw9 bw9Var = this.b;
                switch (b) {
                    case 0:
                        if (!bw9Var.W && bw9Var.y != null) {
                            bw9Var.K();
                            bw9.b(bw9Var.y.b, bw9Var.f.getText());
                            yv9 yv9Var = bw9Var.H;
                            if (yv9Var != null) {
                                ((pr9) yv9Var).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (bw9Var.y != null) {
                            bw9Var.v();
                            yv9 yv9Var2 = bw9Var.H;
                            if (yv9Var2 != null) {
                                ((pr9) yv9Var2).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        wp9Var2.setVisibility(8);
        addView(wp9Var2, euh.e(-1, -2, 51));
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
        pageBlock.text = dw9.f(charSequence);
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
        nm0 nm0Var = this.y;
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                if (nm0Var.p) {
                    i = 2131753967;
                } else {
                    i = 2131753983;
                }
                return fj6.M0(i, null);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return fj6.M0(2131753982, null);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                    return fj6.M0(2131753981, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                    return fj6.M0(2131753980, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                    return fj6.M0(2131753979, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                    return fj6.M0(2131753978, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    return fj6.M0(2131753972, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    return fj6.M0(2131753969, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    return fj6.M0(2131753969, null);
                }
                if (nm0Var.q) {
                    return fj6.M0(2131753968, null);
                }
            }
        }
        return null;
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

    public static boolean k(wp9 wp9Var, int i, int i2, int i3, int i4) {
        if (wp9Var.length() != 0 || i3 < i || i3 > wp9Var.getWidth() + i || i4 < i2 || i4 > wp9Var.getHeight() + i2) {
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

    public static aw9 q(nm0 nm0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str != null && nm0Var != null) {
            String trim = str.trim();
            int i3 = 2;
            if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
                return new aw9(new TL_iv.pageBlockDivider(), 0, 0);
            }
            String lowerCase = trim.toLowerCase();
            if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
                return new aw9(u(charAt - '0'), nm0Var.c, nm0Var.d);
            }
            if (!lowerCase.equals("/code") && !lowerCase.equals("/pre") && !lowerCase.equals("/preformatted")) {
                if (lowerCase.equals("/footer")) {
                    return new aw9(new TL_iv.pageBlockFooter(), 0, 0);
                }
                if (!lowerCase.equals("/quote") && !lowerCase.equals("/blockquote")) {
                    if (lowerCase.equals("/pullquote")) {
                        TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                        pageblockpullquote.caption = new TL_iv.textEmpty();
                        return new aw9(pageblockpullquote, 0, 0);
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
                                return new aw9(t(i3, i), 0, 0);
                            }
                        }
                        i = 2;
                        return new aw9(t(i3, i), 0, 0);
                    } else {
                        return null;
                    }
                }
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new aw9(pageblockblockquote, 0, 0);
            }
            return new aw9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static aw9 r(nm0 nm0Var, String str) {
        int length;
        boolean z;
        char charAt;
        if (nm0Var != null && str != null && (length = str.length()) >= 2) {
            int i = length - 1;
            if (str.charAt(i) == ' ') {
                TL_iv.PageBlock pageBlock = nm0Var.b;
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
                        return new aw9(u(i2), nm0Var.c, nm0Var.d);
                    }
                    return null;
                } else if (z2) {
                    if (nm0Var.c == 0 && length == 2) {
                        char charAt2 = str.charAt(0);
                        if (charAt2 != '-' && charAt2 != '*' && charAt2 != '+') {
                            if (charAt2 == '|') {
                                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                                pageblockblockquote.caption = new TL_iv.textEmpty();
                                return new aw9(pageblockblockquote, 0, 0);
                            }
                        } else {
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            c(pageblockparagraph, "");
                            return new aw9(pageblockparagraph, 1, 0);
                        }
                    }
                    if (nm0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
                        return s(false);
                    }
                    if (nm0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
                        char charAt3 = str.charAt(1);
                        if (charAt3 == ' ') {
                            return s(false);
                        }
                        if (charAt3 == 'x' || charAt3 == 'X') {
                            return s(true);
                        }
                    }
                    if (nm0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
                        TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                        c(pageblockparagraph2, "");
                        return new aw9(pageblockparagraph2, 1, 1);
                    } else if (nm0Var.c == 0 && length == 4) {
                        char charAt4 = str.charAt(0);
                        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
                            return new aw9(new TL_iv.pageBlockDivider(), 0, 0);
                        }
                        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
                            return new aw9(new TL_iv.pageBlockPreformatted(), 0, 0);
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

    public static aw9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new aw9(pageblockparagraph, 1, 0, true, z);
    }

    public static TL_iv.pageBlockTable t(int i, int i2) {
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.striped = false;
        pageblocktable.title = new TL_iv.textEmpty();
        pageblocktable.rows = new ArrayList<>();
        for (int i3 = 0; i3 < i; i3++) {
            jkc jkcVar = new jkc();
            jkcVar.cells = new ArrayList<>();
            for (int i4 = 0; i4 < i2; i4++) {
                jkcVar.cells.add(dhe.f());
            }
            pageblocktable.rows.add(jkcVar);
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

    public static boolean x(wp9 wp9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = wp9Var.getLayout();
        if (layout != null && wp9Var.length() != 0) {
            int paddingLeft = i3 - (wp9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (wp9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = nm.M(24.0f);
                int max = Math.max(0, (wp9Var.getWidth() - wp9Var.getPaddingLeft()) - wp9Var.getPaddingRight());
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
        return dw9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return dw9.r(pageBlock.text, pageBlock, true);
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
        nm0 nm0Var = this.y;
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                xq9 xq9Var = new xq9(this, (byte) 1);
                this.K = xq9Var;
                postDelayed(xq9Var, 100L);
                return;
            }
        }
        this.M++;
        Editable text = this.f.getText();
        if (text != null) {
            for (zl2 zl2Var : (zl2[]) text.getSpans(0, text.length(), zl2.class)) {
                text.removeSpan(zl2Var);
            }
        }
        this.L = null;
    }

    public final void C(ep9 ep9Var) {
        if (this.H != null && this.y != null && ep9Var != null) {
            List<String> list = ep9Var.c;
            if (!list.isEmpty()) {
                for (String str : list) {
                    int p = p(str);
                    if (p != 0) {
                        ((pr9) this.H).c(this.y, p);
                        return;
                    }
                    aw9 q = q(this.y, str);
                    if (q == null) {
                        q = r(this.y, sh4.q(str, " "));
                        continue;
                    }
                    if (q != null) {
                        ((pr9) this.H).d(this.y, q.a, q.b, q.c, q.d, q.e);
                        return;
                    }
                }
            }
        }
    }

    public final void D(Editable editable) {
        nn[] nnVarArr;
        nm0 nm0Var = this.y;
        if (nm0Var != null && fs9.H3(nm0Var.b) && nu8.B(editable)) {
            wp9 wp9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = wp9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((wp9Var.getTextSize() * 0.85f) / 1.2f));
            for (lz3 lz3Var : (lz3[]) editable.getSpans(0, editable.length(), lz3.class)) {
                lz3Var.b = 0.85f;
            }
            for (nn nnVar : (nn[]) editable.getSpans(0, editable.length(), nn.class)) {
                nnVar.replaceFontMetrics(fontMetricsInt);
                nnVar.setSize(max);
            }
        }
    }

    public final void F() {
        yv9 yv9Var;
        int i;
        int i2;
        nm0 nm0Var = this.y;
        if (nm0Var != null && nm0Var.c > 0 && (yv9Var = this.H) != null) {
            int b = ((pr9) yv9Var).b(nm0Var);
            int a = ((pr9) this.H).a(this.y);
            nm0 nm0Var2 = this.y;
            if (nm0Var2.n) {
                if (nm0Var2.l <= 0) {
                    b = 0;
                } else {
                    b = nm.M(((i2 - 1) << 4) + 10);
                }
            }
            nm0 nm0Var3 = this.y;
            if (nm0Var3.o) {
                if (nm0Var3.m <= 0) {
                    a = 0;
                } else {
                    a = nm.M(((i - 1) << 4) + 10);
                }
            }
            if (b != getPaddingTop() || a != getPaddingBottom()) {
                setPadding(getPaddingLeft(), b, getPaddingRight(), a);
            }
        }
    }

    public final void G() {
        nm0 nm0Var = this.y;
        wp9 wp9Var = this.f;
        wp9 wp9Var2 = this.h;
        if (nm0Var != null && n(nm0Var.b) && (wp9Var.length() > 0 || wp9Var2.length() > 0)) {
            if (wp9Var2.getVisibility() != 0) {
                wp9Var2.setVisibility(0);
                requestLayout();
            }
        } else if (wp9Var2.getVisibility() != 8) {
            if (wp9Var2.isFocused()) {
                wp9Var.requestFocus();
            }
            wp9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        wp9 wp9Var = this.f;
        if (wp9Var.getText() != null) {
            Editable text = wp9Var.getText();
            int i2 = -1;
            if (m() && ((TL_iv.pageBlockBlockquote) this.y.b).collapsed && (layout = wp9Var.getLayout()) != null && layout.getLineCount() > 3 && (lineStart = layout.getLineStart(3)) < (i = text.length())) {
                i2 = lineStart;
            } else {
                i = -1;
            }
            if (i2 == this.U && i == this.V) {
                return;
            }
            this.W = true;
            try {
                fm fmVar = this.T;
                if (fmVar != null) {
                    text.removeSpan(fmVar);
                }
                if (i2 >= 0) {
                    fm fmVar2 = this.T;
                    if (fmVar2 == null) {
                        fmVar2 = new fm(this, (byte) 2);
                        this.T = fmVar2;
                    }
                    text.setSpan(fmVar2, i2, i, 33);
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
        wp9 wp9Var = this.h;
        if (wp9Var != null) {
            wp9Var.updateColors();
        }
        int i = yle.A6;
        ule uleVar = this.a;
        this.d.setTextColor(yle.u0(i, uleVar));
        if (this.O != null) {
            int u0 = yle.u0(yle.xi, uleVar);
            Drawable drawable = this.O;
            if (drawable != this.a0 || u0 != this.b0) {
                this.a0 = drawable;
                this.b0 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        al9 al9Var = this.N;
        if (al9Var != null) {
            zzh.a(al9Var, uleVar);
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
            nm.F2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = yle.c6;
            ane.R(linearLayout3, yle.W(yle.u0(i, this.a), nm.M(3.0f), nm.M(3.0f)), null, ane.M(i), this.a);
            this.s.setPadding(nm.M(6.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
            addView(this.s, euh.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, euh.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(2131230877);
            this.s.addView(this.x, euh.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            ex8 ex8Var = gm2.a;
            synchronized (ex8Var.a) {
                if (!ex8Var.f) {
                    ex8Var.b.execute(new yw8(ex8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new tv9(this, (byte) 1));
            this.s.setOnLongClickListener(new Object());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = yle.A6;
        int u0 = yle.u0(i2, this.a);
        float f2 = 0.75f;
        if (TextUtils.isEmpty(str)) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        yle.q1(f, u0);
        if (TextUtils.isEmpty(str)) {
            f2 = 0.5f;
        }
        wme K = ane.K(f2, i2);
        ImageView imageView2 = this.x;
        ule uleVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f3 = K.d;
        int P = ane.P(i3, -1, 2, f3, uleVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        ane.N(imageView2, 5, i3, -1, 2, f3, uleVar, P, porterDuffColorFilter).h = mode;
        ane.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(fj6.M0(2131753970, null));
        } else {
            textView2.setText(zb7.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        Typeface typeface;
        nm0 nm0Var = this.y;
        boolean z = false;
        if (nm0Var != null && nm0Var.d > 0) {
            wp9 wp9Var = this.f;
            if (wp9Var.length() > 0 && (wp9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        if (z) {
            typeface = nm.o();
        } else {
            typeface = null;
        }
        this.d.setTypeface(typeface);
        nm0 nm0Var2 = this.y;
        if (nm0Var2 != null && nm0Var2.d > 0) {
            a(nm0Var2);
        }
    }

    public final void a(nm0 nm0Var) {
        int i;
        int e;
        int i2;
        nm0 nm0Var2;
        int i3;
        String k;
        int i4 = nm0Var.c;
        vv8 vv8Var = this.e;
        u8 u8Var = this.d;
        View view = this.c;
        if (i4 <= 0) {
            view.setVisibility(8);
            u8Var.setVisibility(8);
            vv8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = nm.M(24.0f) * (i4 - 1);
        view.setLayoutParams(layoutParams);
        if (i4 > 1) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (nm0Var.e) {
            u8Var.setVisibility(8);
            vv8Var.setVisibility(0);
            ((CheckBoxBase) vv8Var.b).f(-1, nm0Var.f, false);
            return;
        }
        vv8Var.setVisibility(8);
        u8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) u8Var.getLayoutParams();
        if (nm0Var.d == 0) {
            e = nm.M(18.0f);
        } else {
            yv9 yv9Var = this.H;
            if (yv9Var != null) {
                TextPaint paint = u8Var.getPaint();
                ArrayList arrayList = ((pr9) yv9Var).a.w3;
                int indexOf = arrayList.indexOf(nm0Var);
                if (indexOf >= 0 && (i2 = nm0Var.c) > 0 && nm0Var.d > 0) {
                    int i5 = indexOf;
                    while (i5 > 0) {
                        nm0 nm0Var3 = (nm0) arrayList.get(i5 - 1);
                        int i6 = nm0Var3.c;
                        if (i6 < i2 || (i6 == i2 && nm0Var3.d <= 0)) {
                            break;
                        }
                        i5--;
                    }
                    int i7 = indexOf + 1;
                    while (i7 < arrayList.size() && (i3 = (nm0Var2 = (nm0) arrayList.get(i7)).c) >= i2 && (i3 != i2 || nm0Var2.d > 0)) {
                        i7++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(nm.o());
                    float f = 0.0f;
                    while (i5 < i7) {
                        nm0 nm0Var4 = (nm0) arrayList.get(i5);
                        if (nm0Var4.c == i2 && nm0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(nm0Var4.d + "."));
                        }
                        i5++;
                    }
                    e = zt6.e(10.0f, (int) Math.ceil(f), nm.M(28.0f));
                } else {
                    e = zt6.e(10.0f, (int) Math.ceil(paint.measureText(mob.k(new StringBuilder(), nm0Var.d, "."))), nm.M(28.0f));
                }
            } else {
                int M = nm.M(28.0f);
                TextPaint paint3 = u8Var.getPaint();
                e = zt6.e(10.0f, (int) Math.ceil(paint3.measureText(nm0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            u8Var.setLayoutParams(layoutParams2);
        }
        if (nm0Var.d == 0) {
            k = "";
        } else {
            k = mob.k(new StringBuilder(), nm0Var.d, ".");
        }
        u8Var.setText(k);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.xi));
    }

    public final void d(defpackage.nm0 r27, defpackage.yv9 r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw9.d(nm0, yv9, boolean):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw9.dispatchDraw(android.graphics.Canvas):void");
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
                        yv9 yv9Var = this.H;
                        if (yv9Var != null) {
                            fs9 fs9Var = ((pr9) yv9Var).a;
                            uq9 uq9Var = fs9Var.U3;
                            if (uq9Var != null) {
                                uq9Var.g();
                            }
                            fs9Var.s3.onContentChanged();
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
        rg4 rg4Var;
        int M;
        boolean z;
        if (j()) {
            wp9 wp9Var = this.h;
            if (wp9Var.getVisibility() == 0 && (layout = wp9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.P == null) {
                    this.P = new rg4(this);
                }
                boolean z2 = true;
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + wp9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + wp9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + wp9Var.getPaddingTop() + measuredHeight;
                int M2 = nm.M(3.333f);
                this.P.getClass();
                float A = zt6.A(16.0f, i, M2) - ((nm.M(23.66f) + rg4Var.a) + (nm.M(3.333f) << 1));
                this.P.getClass();
                int i3 = i2 - M2;
                float M3 = i3 - nm.M(17.66f);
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
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + nm.M(4.0f)) + M) + M2) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        nm0 nm0Var = this.y;
        if (nm0Var != null) {
            g(nm0Var.b);
        }
        wp9 wp9Var = this.h;
        if (wp9Var.getVisibility() != 0) {
            wp9Var.setVisibility(0);
            requestLayout();
        }
        wp9Var.P();
        wp9Var.setSelection(wp9Var.length());
    }

    public wp9 getAuthorEditText() {
        return this.h;
    }

    public wp9 getEditText() {
        return this.f;
    }

    public nm0 getRow() {
        return this.y;
    }

    public dr4 getStyleDelegate() {
        return this.f;
    }

    @Override
    public final void h(ArrayList arrayList) {
        Layout layout;
        wp9 wp9Var = this.f;
        Layout layout2 = wp9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new dv9(layout2, wp9Var.getPaddingLeft() + wp9Var.getLeft() + linearLayout.getLeft(), wp9Var.getPaddingTop() + wp9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        wp9 wp9Var2 = this.h;
        if (wp9Var2.getVisibility() == 0 && (layout = wp9Var2.getLayout()) != null) {
            arrayList.add(new dv9(layout, wp9Var2.getPaddingLeft() + wp9Var2.getLeft(), wp9Var2.getPaddingTop() + wp9Var2.getTop(), (byte) 2));
        }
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
        nm0 nm0Var = this.y;
        if (nm0Var != null && (nm0Var.b instanceof TL_iv.pageBlockBlockquote)) {
            return true;
        }
        return false;
    }

    public final void o(boolean z) {
        yv9 yv9Var;
        this.f.setHint(getHint());
        if (!z && (yv9Var = this.H) != null) {
            ((pr9) yv9Var).a.s3.c(this, null);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        wp9 wp9Var = this.h;
        if (wp9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        wp9Var.layout(paddingLeft, measuredHeight, wp9Var.getMeasuredWidth() + paddingLeft, wp9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        wp9 wp9Var = this.h;
        if (wp9Var.getVisibility() == 8) {
            this.S = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        wp9Var.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
        int measuredHeight = linearLayout.getMeasuredHeight() + getPaddingTop();
        int paddingBottom = getPaddingBottom() + wp9Var.getMeasuredHeight() + measuredHeight;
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
            if (getBackground() instanceof nq9) {
                ((nq9) getBackground()).a(yle.u0(yle.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void v() {
        nm0 nm0Var = this.y;
        if (nm0Var != null && n(nm0Var.b)) {
            TL_iv.PageBlock pageBlock = this.y.b;
            TL_iv.RichText f = dw9.f(this.h.getText());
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
            rg4 rg4Var = this.P;
            if (rg4Var != null) {
                if (drawable != ((uo) rg4Var.e) && drawable != ((vb9) rg4Var.f)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void w() {
        nm0 nm0Var = this.y;
        if (nm0Var != null) {
            b(nm0Var.b, this.f.getText());
        }
    }
}
