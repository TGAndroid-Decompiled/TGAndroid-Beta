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
public final class cp9 extends FrameLayout implements tqb, bpb {
    public zo9 E;
    public boolean F;
    public boolean G;
    public xj9 H;
    public String I;
    public int J;
    public td9 K;
    public Drawable L;
    public cd4 M;
    public final RectF N;
    public boolean O;
    public int P;
    public zl Q;
    public int R;
    public int S;
    public boolean T;
    public Drawable U;
    public int V;
    public boolean W;
    public final wqb a;
    public final Paint a0;
    public final LinearLayout b;
    public final View c;
    public final t8 d;
    public final fi9 e;
    public final vi9 f;
    public final vi9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public ml0 y;

    public cp9(Context context, wqb wqbVar) {
        super(context);
        this.r = new ArrayList();
        this.N = new RectF();
        this.R = -1;
        this.S = -1;
        this.a0 = new Paint(1);
        this.a = wqbVar;
        setPadding(hm.L(16.0f), hm.L(5.0f), hm.L(16.0f), hm.L(4.66f));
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
        t8Var.setPaddingRelative(hm.L(6.0f), 0, 0, 0);
        t8Var.setSingleLine(true);
        t8Var.setIncludeFontPadding(false);
        t8Var.setTextSize(1, 16.0f);
        linearLayout.addView(t8Var, dve.o(18, -2));
        fi9 fi9Var = new fi9(context, wqbVar);
        this.e = fi9Var;
        fi9Var.setVisibility(8);
        fi9Var.setOnClickListener(new uo9(this, (byte) 0));
        linearLayout.addView(fi9Var, dve.o(18, -2));
        vi9 vi9Var = new vi9(context, wqbVar);
        this.f = vi9Var;
        vi9Var.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        vi9Var.setListener(new xo9(this));
        vi9Var.setDelegate(new ev3(this) {
            public final cp9 b;

            {
                this.b = this;
            }

            @Override
            public final void c() {
                byte b = r2;
                cp9 cp9Var = this.b;
                switch (b) {
                    case 0:
                        if (!cp9Var.T && cp9Var.y != null) {
                            cp9Var.K();
                            cp9.b(cp9Var.y.b, cp9Var.f.getText());
                            zo9 zo9Var = cp9Var.E;
                            if (zo9Var != null) {
                                ((rk9) zo9Var).a.Y3();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (cp9Var.y != null) {
                            cp9Var.v();
                            zo9 zo9Var2 = cp9Var.E;
                            if (zo9Var2 != null) {
                                ((rk9) zo9Var2).a.Y3();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        vi9Var.setOnFocusChangeListener(new ut0(this, (byte) 17));
        linearLayout.addView(vi9Var, dve.l(1.0f, 0, -2));
        addView(linearLayout, dve.e(-1, -2, 51));
        vi9 vi9Var2 = new vi9(context, wqbVar);
        this.h = vi9Var2;
        vi9Var2.setPadding(hm.L(2.0f), hm.L(2.0f), hm.L(2.0f), hm.L(1.0f));
        vi9Var2.setAllowNewlines(false);
        vi9Var2.setInputType(147457);
        vi9Var2.setListener(new yo9(this));
        vi9Var2.setDelegate(new ev3(this) {
            public final cp9 b;

            {
                this.b = this;
            }

            @Override
            public final void c() {
                byte b = r2;
                cp9 cp9Var = this.b;
                switch (b) {
                    case 0:
                        if (!cp9Var.T && cp9Var.y != null) {
                            cp9Var.K();
                            cp9.b(cp9Var.y.b, cp9Var.f.getText());
                            zo9 zo9Var = cp9Var.E;
                            if (zo9Var != null) {
                                ((rk9) zo9Var).a.Y3();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (cp9Var.y != null) {
                            cp9Var.v();
                            zo9 zo9Var2 = cp9Var.E;
                            if (zo9Var2 != null) {
                                ((rk9) zo9Var2).a.Y3();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        vi9Var2.setVisibility(8);
        addView(vi9Var2, dve.e(-1, -2, 51));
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
        pageBlock.text = ep9.f(charSequence);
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
        ml0 ml0Var = this.y;
        if (ml0Var != null) {
            TL_iv.PageBlock pageBlock = ml0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                if (ml0Var.p) {
                    i = 2131753975;
                } else {
                    i = 2131753991;
                }
                return nd6.M0(i, null);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return nd6.M0(2131753990, null);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                    return nd6.M0(2131753989, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                    return nd6.M0(2131753988, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                    return nd6.M0(2131753987, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                    return nd6.M0(2131753986, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    return nd6.M0(2131753980, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    return nd6.M0(2131753977, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    return nd6.M0(2131753977, null);
                }
                if (ml0Var.q) {
                    return nd6.M0(2131753976, null);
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

    public static boolean j(vi9 vi9Var, int i, int i2, int i3, int i4) {
        if (vi9Var.length() != 0 || i3 < i || i3 > vi9Var.getWidth() + i || i4 < i2 || i4 > vi9Var.getHeight() + i2) {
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

    public static bp9 q(ml0 ml0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str != null && ml0Var != null) {
            String trim = str.trim();
            int i3 = 2;
            if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
                return new bp9(new TL_iv.pageBlockDivider(), 0, 0);
            }
            String lowerCase = trim.toLowerCase();
            if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
                return new bp9(u(charAt - '0'), ml0Var.c, ml0Var.d);
            }
            if (!lowerCase.equals("/code") && !lowerCase.equals("/pre") && !lowerCase.equals("/preformatted")) {
                if (lowerCase.equals("/footer")) {
                    return new bp9(new TL_iv.pageBlockFooter(), 0, 0);
                }
                if (!lowerCase.equals("/quote") && !lowerCase.equals("/blockquote")) {
                    if (lowerCase.equals("/pullquote")) {
                        TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                        pageblockpullquote.caption = new TL_iv.textEmpty();
                        return new bp9(pageblockpullquote, 0, 0);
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
                                return new bp9(t(i3, i), 0, 0);
                            }
                        }
                        i = 2;
                        return new bp9(t(i3, i), 0, 0);
                    } else {
                        return null;
                    }
                }
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new bp9(pageblockblockquote, 0, 0);
            }
            return new bp9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static bp9 r(ml0 ml0Var, String str) {
        int length;
        boolean z;
        char charAt;
        if (ml0Var != null && str != null && (length = str.length()) >= 2) {
            int i = length - 1;
            if (str.charAt(i) == ' ') {
                TL_iv.PageBlock pageBlock = ml0Var.b;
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
                        return new bp9(u(i2), ml0Var.c, ml0Var.d);
                    }
                    return null;
                } else if (z2) {
                    if (ml0Var.c == 0 && length == 2) {
                        char charAt2 = str.charAt(0);
                        if (charAt2 != '-' && charAt2 != '*' && charAt2 != '+') {
                            if (charAt2 == '|') {
                                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                                pageblockblockquote.caption = new TL_iv.textEmpty();
                                return new bp9(pageblockblockquote, 0, 0);
                            }
                        } else {
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            c(pageblockparagraph, "");
                            return new bp9(pageblockparagraph, 1, 0);
                        }
                    }
                    if (ml0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
                        return s(false);
                    }
                    if (ml0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
                        char charAt3 = str.charAt(1);
                        if (charAt3 == ' ') {
                            return s(false);
                        }
                        if (charAt3 == 'x' || charAt3 == 'X') {
                            return s(true);
                        }
                    }
                    if (ml0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
                        TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                        c(pageblockparagraph2, "");
                        return new bp9(pageblockparagraph2, 1, 1);
                    } else if (ml0Var.c == 0 && length == 4) {
                        char charAt4 = str.charAt(0);
                        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
                            return new bp9(new TL_iv.pageBlockDivider(), 0, 0);
                        }
                        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
                            return new bp9(new TL_iv.pageBlockPreformatted(), 0, 0);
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

    public static bp9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new bp9(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(amb.f());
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

    public static boolean x(vi9 vi9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = vi9Var.getLayout();
        if (layout != null && vi9Var.length() != 0) {
            int paddingLeft = i3 - (vi9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (vi9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int L = hm.L(24.0f);
                int max = Math.max(0, (vi9Var.getWidth() - vi9Var.getPaddingLeft()) - vi9Var.getPaddingRight());
                float f = L;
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
        return ep9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return ep9.r(pageBlock.text, pageBlock, true);
    }

    public final void A() {
        this.f.O();
    }

    public final void B() {
        Runnable runnable = this.H;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.H = null;
        }
        ml0 ml0Var = this.y;
        if (ml0Var != null) {
            TL_iv.PageBlock pageBlock = ml0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                xj9 xj9Var = new xj9(this, (byte) 1);
                this.H = xj9Var;
                postDelayed(xj9Var, 100L);
                return;
            }
        }
        this.J++;
        Editable text = this.f.getText();
        if (text != null) {
            for (ml2 ml2Var : (ml2[]) text.getSpans(0, text.length(), ml2.class)) {
                text.removeSpan(ml2Var);
            }
        }
        this.I = null;
    }

    public final void C(ci9 ci9Var) {
        if (this.E != null && this.y != null && ci9Var != null) {
            List<String> list = ci9Var.c;
            if (!list.isEmpty()) {
                for (String str : list) {
                    int p = p(str);
                    if (p != 0) {
                        ((rk9) this.E).c(this.y, p);
                        return;
                    }
                    bp9 q = q(this.y, str);
                    if (q == null) {
                        q = r(this.y, te4.o(str, " "));
                        continue;
                    }
                    if (q != null) {
                        ((rk9) this.E).d(this.y, q.a, q.b, q.c, q.d, q.e);
                        return;
                    }
                }
            }
        }
    }

    public final void D(Editable editable) {
        hn[] hnVarArr;
        ml0 ml0Var = this.y;
        if (ml0Var != null && hl9.A3(ml0Var.b) && um8.A(editable)) {
            vi9 vi9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = vi9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((vi9Var.getTextSize() * 0.85f) / 1.2f));
            for (rw3 rw3Var : (rw3[]) editable.getSpans(0, editable.length(), rw3.class)) {
                rw3Var.b = 0.85f;
            }
            for (hn hnVar : (hn[]) editable.getSpans(0, editable.length(), hn.class)) {
                hnVar.replaceFontMetrics(fontMetricsInt);
                hnVar.setSize(max);
            }
        }
    }

    public final void F() {
        zo9 zo9Var;
        int i;
        int i2;
        ml0 ml0Var = this.y;
        if (ml0Var != null && ml0Var.c > 0 && (zo9Var = this.E) != null) {
            int b = ((rk9) zo9Var).b(ml0Var);
            int a = ((rk9) this.E).a(this.y);
            ml0 ml0Var2 = this.y;
            if (ml0Var2.n) {
                if (ml0Var2.l <= 0) {
                    b = 0;
                } else {
                    b = hm.L(((i2 - 1) << 4) + 10);
                }
            }
            ml0 ml0Var3 = this.y;
            if (ml0Var3.o) {
                if (ml0Var3.m <= 0) {
                    a = 0;
                } else {
                    a = hm.L(((i - 1) << 4) + 10);
                }
            }
            if (b != getPaddingTop() || a != getPaddingBottom()) {
                setPadding(getPaddingLeft(), b, getPaddingRight(), a);
            }
        }
    }

    public final void G() {
        ml0 ml0Var = this.y;
        vi9 vi9Var = this.f;
        vi9 vi9Var2 = this.h;
        if (ml0Var != null && n(ml0Var.b) && (vi9Var.length() > 0 || vi9Var2.length() > 0)) {
            if (vi9Var2.getVisibility() != 0) {
                vi9Var2.setVisibility(0);
                requestLayout();
            }
        } else if (vi9Var2.getVisibility() != 8) {
            if (vi9Var2.isFocused()) {
                vi9Var.requestFocus();
            }
            vi9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        vi9 vi9Var = this.f;
        if (vi9Var.getText() != null) {
            Editable text = vi9Var.getText();
            int i2 = -1;
            if (m() && ((TL_iv.pageBlockBlockquote) this.y.b).collapsed && (layout = vi9Var.getLayout()) != null && layout.getLineCount() > 3 && (lineStart = layout.getLineStart(3)) < (i = text.length())) {
                i2 = lineStart;
            } else {
                i = -1;
            }
            if (i2 == this.R && i == this.S) {
                return;
            }
            this.T = true;
            try {
                zl zlVar = this.Q;
                if (zlVar != null) {
                    text.removeSpan(zlVar);
                }
                if (i2 >= 0) {
                    zl zlVar2 = this.Q;
                    if (zlVar2 == null) {
                        zlVar2 = new zl(this, (byte) 2);
                        this.Q = zlVar2;
                    }
                    text.setSpan(zlVar2, i2, i, 33);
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
        vi9 vi9Var = this.h;
        if (vi9Var != null) {
            vi9Var.updateColors();
        }
        int i = brb.G6;
        wqb wqbVar = this.a;
        this.d.setTextColor(brb.v0(i, wqbVar));
        if (this.L != null) {
            int v0 = brb.v0(brb.Fi, wqbVar);
            Drawable drawable = this.L;
            if (drawable != this.U || v0 != this.V) {
                this.U = drawable;
                this.V = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
        }
        td9 td9Var = this.K;
        if (td9Var != null) {
            x0f.a(td9Var, wqbVar);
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
            hm.B2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = brb.i6;
            asb.R(linearLayout3, brb.Y(brb.v0(i, this.a), hm.L(3.0f), hm.L(3.0f)), null, asb.M(i), this.a);
            this.s.setPadding(hm.L(6.0f), hm.L(2.0f), hm.L(2.0f), hm.L(2.0f));
            addView(this.s, dve.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, dve.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(2131230874);
            this.s.addView(this.x, dve.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            kp8 kp8Var = tl2.a;
            synchronized (kp8Var.a) {
                if (!kp8Var.f) {
                    kp8Var.b.execute(new fp8(kp8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new uo9(this, (byte) 1));
            this.s.setOnLongClickListener(new Object());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = brb.G6;
        int v0 = brb.v0(i2, this.a);
        float f2 = 0.75f;
        if (TextUtils.isEmpty(str)) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        brb.p1(f, v0);
        if (TextUtils.isEmpty(str)) {
            f2 = 0.5f;
        }
        wrb K = asb.K(f2, i2);
        ImageView imageView2 = this.x;
        wqb wqbVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f3 = K.d;
        int P = asb.P(i3, -1, 2, f3, wqbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        asb.N(imageView2, 5, i3, -1, 2, f3, wqbVar, P, porterDuffColorFilter).h = mode;
        asb.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(nd6.M0(2131753978, null));
        } else {
            textView2.setText(p67.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        Typeface typeface;
        ml0 ml0Var = this.y;
        boolean z = false;
        if (ml0Var != null && ml0Var.d > 0) {
            vi9 vi9Var = this.f;
            if (vi9Var.length() > 0 && (vi9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        if (z) {
            typeface = hm.o();
        } else {
            typeface = null;
        }
        this.d.setTypeface(typeface);
        ml0 ml0Var2 = this.y;
        if (ml0Var2 != null && ml0Var2.d > 0) {
            a(ml0Var2);
        }
    }

    public final void a(ml0 ml0Var) {
        int i;
        int e;
        int i2;
        ml0 ml0Var2;
        int i3;
        String l;
        int i4 = ml0Var.c;
        fi9 fi9Var = this.e;
        t8 t8Var = this.d;
        View view = this.c;
        if (i4 <= 0) {
            view.setVisibility(8);
            t8Var.setVisibility(8);
            fi9Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = hm.L(24.0f) * (i4 - 1);
        view.setLayoutParams(layoutParams);
        if (i4 > 1) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (ml0Var.e) {
            t8Var.setVisibility(8);
            fi9Var.setVisibility(0);
            ((CheckBoxBase) fi9Var.b).f(-1, ml0Var.f, false);
            return;
        }
        fi9Var.setVisibility(8);
        t8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) t8Var.getLayoutParams();
        if (ml0Var.d == 0) {
            e = hm.L(18.0f);
        } else {
            zo9 zo9Var = this.E;
            if (zo9Var != null) {
                TextPaint paint = t8Var.getPaint();
                ArrayList arrayList = ((rk9) zo9Var).a.t3;
                int indexOf = arrayList.indexOf(ml0Var);
                if (indexOf >= 0 && (i2 = ml0Var.c) > 0 && ml0Var.d > 0) {
                    int i5 = indexOf;
                    while (i5 > 0) {
                        ml0 ml0Var3 = (ml0) arrayList.get(i5 - 1);
                        int i6 = ml0Var3.c;
                        if (i6 < i2 || (i6 == i2 && ml0Var3.d <= 0)) {
                            break;
                        }
                        i5--;
                    }
                    int i7 = indexOf + 1;
                    while (i7 < arrayList.size() && (i3 = (ml0Var2 = (ml0) arrayList.get(i7)).c) >= i2 && (i3 != i2 || ml0Var2.d > 0)) {
                        i7++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(hm.o());
                    float f = 0.0f;
                    while (i5 < i7) {
                        ml0 ml0Var4 = (ml0) arrayList.get(i5);
                        if (ml0Var4.c == i2 && ml0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(ml0Var4.d + "."));
                        }
                        i5++;
                    }
                    e = ow6.e(10.0f, (int) Math.ceil(f), hm.L(28.0f));
                } else {
                    e = ow6.e(10.0f, (int) Math.ceil(paint.measureText(mk9.l(new StringBuilder(), ml0Var.d, "."))), hm.L(28.0f));
                }
            } else {
                int L = hm.L(28.0f);
                TextPaint paint3 = t8Var.getPaint();
                e = ow6.e(10.0f, (int) Math.ceil(paint3.measureText(ml0Var.d + ".")), L);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            t8Var.setLayoutParams(layoutParams2);
        }
        if (ml0Var.d == 0) {
            l = "";
        } else {
            l = mk9.l(new StringBuilder(), ml0Var.d, ".");
        }
        t8Var.setText(l);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Fi));
    }

    public final void d(defpackage.ml0 r27, defpackage.zo9 r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cp9.d(ml0, zo9, boolean):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cp9.dispatchDraw(android.graphics.Canvas):void");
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
                        zo9 zo9Var = this.E;
                        if (zo9Var != null) {
                            hl9 hl9Var = ((rk9) zo9Var).a;
                            uj9 uj9Var = hl9Var.R3;
                            if (uj9Var != null) {
                                uj9Var.g();
                            }
                            hl9Var.p3.onContentChanged();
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
        cd4 cd4Var;
        int L;
        boolean z;
        if (i()) {
            vi9 vi9Var = this.h;
            if (vi9Var.getVisibility() == 0 && (layout = vi9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.M == null) {
                    this.M = new cd4(this);
                }
                boolean z2 = true;
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + vi9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + vi9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + vi9Var.getPaddingTop() + measuredHeight;
                int L2 = hm.L(3.333f);
                this.M.getClass();
                float x = ow6.x(16.0f, i, L2) - ((hm.L(23.66f) + cd4Var.a) + (hm.L(3.333f) << 1));
                this.M.getClass();
                int i3 = i2 - L2;
                float L3 = i3 - hm.L(17.66f);
                float f = i3;
                if (lineRight > x) {
                    z = true;
                } else {
                    z = false;
                }
                if (lineBottom <= L3 || lineTop >= f) {
                    z2 = false;
                }
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + hm.L(4.0f)) + L) + L2) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        ml0 ml0Var = this.y;
        if (ml0Var != null) {
            g(ml0Var.b);
        }
        vi9 vi9Var = this.h;
        if (vi9Var.getVisibility() != 0) {
            vi9Var.setVisibility(0);
            requestLayout();
        }
        vi9Var.O();
        vi9Var.setSelection(vi9Var.length());
    }

    public vi9 getAuthorEditText() {
        return this.h;
    }

    public vi9 getEditText() {
        return this.f;
    }

    public ml0 getRow() {
        return this.y;
    }

    public nn4 getStyleDelegate() {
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
        vi9 vi9Var = this.f;
        Layout layout2 = vi9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new eo9(layout2, vi9Var.getPaddingLeft() + vi9Var.getLeft() + linearLayout.getLeft(), vi9Var.getPaddingTop() + vi9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        vi9 vi9Var2 = this.h;
        if (vi9Var2.getVisibility() == 0 && (layout = vi9Var2.getLayout()) != null) {
            arrayList.add(new eo9(layout, vi9Var2.getPaddingLeft() + vi9Var2.getLeft(), vi9Var2.getPaddingTop() + vi9Var2.getTop(), (byte) 2));
        }
    }

    public final boolean l() {
        if (this.h.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        ml0 ml0Var = this.y;
        if (ml0Var != null && (ml0Var.b instanceof TL_iv.pageBlockBlockquote)) {
            return true;
        }
        return false;
    }

    public final void o(boolean z) {
        zo9 zo9Var;
        this.f.setHint(getHint());
        if (!z && (zo9Var = this.E) != null) {
            ((rk9) zo9Var).a.p3.b(this, null);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        vi9 vi9Var = this.h;
        if (vi9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        vi9Var.layout(paddingLeft, measuredHeight, vi9Var.getMeasuredWidth() + paddingLeft, vi9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        vi9 vi9Var = this.h;
        if (vi9Var.getVisibility() == 8) {
            this.P = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        vi9Var.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
        int measuredHeight = linearLayout.getMeasuredHeight() + getPaddingTop();
        int paddingBottom = getPaddingBottom() + vi9Var.getMeasuredHeight() + measuredHeight;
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
            if (getBackground() instanceof nj9) {
                ((nj9) getBackground()).a(brb.v0(brb.d6, this.a));
                invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void v() {
        ml0 ml0Var = this.y;
        if (ml0Var != null && n(ml0Var.b)) {
            TL_iv.PageBlock pageBlock = this.y.b;
            TL_iv.RichText f = ep9.f(this.h.getText());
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
            cd4 cd4Var = this.M;
            if (cd4Var != null) {
                if (drawable != ((io) cd4Var.e) && drawable != ((d49) cd4Var.f)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void w() {
        ml0 ml0Var = this.y;
        if (ml0Var != null) {
            b(ml0Var.b, this.f.getText());
        }
    }
}
