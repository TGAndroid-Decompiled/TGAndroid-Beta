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
public final class v2a extends FrameLayout implements w6c, e5c {
    public s2a H;
    public boolean I;
    public boolean J;
    public rx9 K;
    public String L;
    public int M;
    public sr9 N;
    public Drawable O;
    public ok4 P;
    public final RectF Q;
    public boolean R;
    public int S;
    public um T;
    public int U;
    public int V;
    public boolean W;
    public final z6c a;
    public Drawable a0;
    public final LinearLayout b;
    public int b0;
    public final View c;
    public boolean c0;
    public final w8 d;
    public final Paint d0;
    public final a79 e;
    public final pw9 f;
    public final pw9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public mn0 y;

    public v2a(Context context, z6c z6cVar) {
        super(context);
        this.r = new ArrayList();
        this.Q = new RectF();
        this.U = -1;
        this.V = -1;
        this.d0 = new Paint(1);
        this.a = z6cVar;
        setPadding(cn.M(16.0f), cn.M(5.0f), cn.M(16.0f), cn.M(4.66f));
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
        w8Var.setPaddingRelative(cn.M(6.0f), 0, 0, 0);
        w8Var.setSingleLine(true);
        w8Var.setIncludeFontPadding(false);
        w8Var.setTextSize(1, 16.0f);
        linearLayout.addView(w8Var, eff.o(18, -2));
        a79 a79Var = new a79(context, z6cVar);
        this.e = a79Var;
        a79Var.setVisibility(8);
        a79Var.setOnClickListener(new n2a(this, (byte) 0));
        linearLayout.addView(a79Var, eff.o(18, -2));
        pw9 pw9Var = new pw9(context, z6cVar);
        this.f = pw9Var;
        pw9Var.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        pw9Var.setListener(new q2a(this));
        pw9Var.setDelegate(new p04(this) {
            public final v2a b;

            {
                this.b = this;
            }

            @Override
            public final void u() {
                byte b = r2;
                v2a v2aVar = this.b;
                switch (b) {
                    case 0:
                        if (!v2aVar.W && v2aVar.y != null) {
                            v2aVar.K();
                            v2a.b(v2aVar.y.b, v2aVar.f.getText());
                            s2a s2aVar = v2aVar.H;
                            if (s2aVar != null) {
                                ((jy9) s2aVar).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (v2aVar.y != null) {
                            v2aVar.v();
                            s2a s2aVar2 = v2aVar.H;
                            if (s2aVar2 != null) {
                                ((jy9) s2aVar2).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        pw9Var.setOnFocusChangeListener(new pv0(this, (byte) 17));
        linearLayout.addView(pw9Var, eff.l(1.0f, 0, -2));
        addView(linearLayout, eff.e(-1, -2, 51));
        pw9 pw9Var2 = new pw9(context, z6cVar);
        this.h = pw9Var2;
        pw9Var2.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(1.0f));
        pw9Var2.setAllowNewlines(false);
        pw9Var2.setInputType(147457);
        pw9Var2.setListener(new r2a(this));
        pw9Var2.setDelegate(new p04(this) {
            public final v2a b;

            {
                this.b = this;
            }

            @Override
            public final void u() {
                byte b = r2;
                v2a v2aVar = this.b;
                switch (b) {
                    case 0:
                        if (!v2aVar.W && v2aVar.y != null) {
                            v2aVar.K();
                            v2a.b(v2aVar.y.b, v2aVar.f.getText());
                            s2a s2aVar = v2aVar.H;
                            if (s2aVar != null) {
                                ((jy9) s2aVar).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (v2aVar.y != null) {
                            v2aVar.v();
                            s2a s2aVar2 = v2aVar.H;
                            if (s2aVar2 != null) {
                                ((jy9) s2aVar2).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        pw9Var2.setVisibility(8);
        addView(pw9Var2, eff.e(-1, -2, 51));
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
        pageBlock.text = x2a.f(charSequence);
    }

    public static void c(TL_iv.PageBlock pageBlock, String str) {
        TL_iv.textPlain textplain = new TL_iv.textPlain();
        textplain.text = str;
        pageBlock.text = textplain;
    }

    private String getHint() {
        int i;
        mn0 mn0Var = this.y;
        if (mn0Var != null) {
            TL_iv.PageBlock pageBlock = mn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                if (mn0Var.p) {
                    i = 2131753967;
                } else {
                    i = 2131753983;
                }
                return uo6.M0(i, null);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return uo6.M0(2131753982, null);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                    return uo6.M0(2131753981, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                    return uo6.M0(2131753980, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                    return uo6.M0(2131753979, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                    return uo6.M0(2131753978, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    return uo6.M0(2131753972, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    return uo6.M0(2131753969, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    return uo6.M0(2131753969, null);
                }
                if (mn0Var.q) {
                    return uo6.M0(2131753968, null);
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

    public static boolean k(pw9 pw9Var, int i, int i2, int i3, int i4) {
        if (pw9Var.length() != 0 || i3 < i || i3 > pw9Var.getWidth() + i || i4 < i2 || i4 > pw9Var.getHeight() + i2) {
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

    public static u2a q(mn0 mn0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str != null && mn0Var != null) {
            String trim = str.trim();
            int i3 = 2;
            if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
                return new u2a(new TL_iv.pageBlockDivider(), 0, 0);
            }
            String lowerCase = trim.toLowerCase();
            if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
                return new u2a(u(charAt - '0'), mn0Var.c, mn0Var.d);
            }
            if (!lowerCase.equals("/code") && !lowerCase.equals("/pre") && !lowerCase.equals("/preformatted")) {
                if (lowerCase.equals("/footer")) {
                    return new u2a(new TL_iv.pageBlockFooter(), 0, 0);
                }
                if (!lowerCase.equals("/quote") && !lowerCase.equals("/blockquote")) {
                    if (lowerCase.equals("/pullquote")) {
                        TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                        pageblockpullquote.caption = new TL_iv.textEmpty();
                        return new u2a(pageblockpullquote, 0, 0);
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
                                return new u2a(t(i3, i), 0, 0);
                            }
                        }
                        i = 2;
                        return new u2a(t(i3, i), 0, 0);
                    } else {
                        return null;
                    }
                }
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new u2a(pageblockblockquote, 0, 0);
            }
            return new u2a(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static u2a r(mn0 mn0Var, String str) {
        int length;
        boolean z;
        char charAt;
        if (mn0Var != null && str != null && (length = str.length()) >= 2) {
            int i = length - 1;
            if (str.charAt(i) == ' ') {
                TL_iv.PageBlock pageBlock = mn0Var.b;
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
                        return new u2a(u(i2), mn0Var.c, mn0Var.d);
                    }
                    return null;
                } else if (z2) {
                    if (mn0Var.c == 0 && length == 2) {
                        char charAt2 = str.charAt(0);
                        if (charAt2 != '-' && charAt2 != '*' && charAt2 != '+') {
                            if (charAt2 == '|') {
                                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                                pageblockblockquote.caption = new TL_iv.textEmpty();
                                return new u2a(pageblockblockquote, 0, 0);
                            }
                        } else {
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            c(pageblockparagraph, "");
                            return new u2a(pageblockparagraph, 1, 0);
                        }
                    }
                    if (mn0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
                        return s(false);
                    }
                    if (mn0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
                        char charAt3 = str.charAt(1);
                        if (charAt3 == ' ') {
                            return s(false);
                        }
                        if (charAt3 == 'x' || charAt3 == 'X') {
                            return s(true);
                        }
                    }
                    if (mn0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
                        TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                        c(pageblockparagraph2, "");
                        return new u2a(pageblockparagraph2, 1, 1);
                    } else if (mn0Var.c == 0 && length == 4) {
                        char charAt4 = str.charAt(0);
                        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
                            return new u2a(new TL_iv.pageBlockDivider(), 0, 0);
                        }
                        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
                            return new u2a(new TL_iv.pageBlockPreformatted(), 0, 0);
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

    public static u2a s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new u2a(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(f2c.f());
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

    public static boolean x(pw9 pw9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = pw9Var.getLayout();
        if (layout != null && pw9Var.length() != 0) {
            int paddingLeft = i3 - (pw9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (pw9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = cn.M(24.0f);
                int max = Math.max(0, (pw9Var.getWidth() - pw9Var.getPaddingLeft()) - pw9Var.getPaddingRight());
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
        return x2a.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return x2a.r(pageBlock.text, pageBlock, true);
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
        mn0 mn0Var = this.y;
        if (mn0Var != null) {
            TL_iv.PageBlock pageBlock = mn0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                rx9 rx9Var = new rx9(this, (byte) 1);
                this.K = rx9Var;
                postDelayed(rx9Var, 100L);
                return;
            }
        }
        this.M++;
        Editable text = this.f.getText();
        if (text != null) {
            for (to2 to2Var : (to2[]) text.getSpans(0, text.length(), to2.class)) {
                text.removeSpan(to2Var);
            }
        }
        this.L = null;
    }

    public final void C(xv9 xv9Var) {
        if (this.H != null && this.y != null && xv9Var != null) {
            List<String> list = xv9Var.c;
            if (!list.isEmpty()) {
                for (String str : list) {
                    int p = p(str);
                    if (p != 0) {
                        ((jy9) this.H).c(this.y, p);
                        return;
                    }
                    u2a q = q(this.y, str);
                    if (q == null) {
                        q = r(this.y, pl4.q(str, " "));
                        continue;
                    }
                    if (q != null) {
                        ((jy9) this.H).d(this.y, q.a, q.b, q.c, q.d, q.e);
                        return;
                    }
                }
            }
        }
    }

    public final void D(Editable editable) {
        co[] coVarArr;
        mn0 mn0Var = this.y;
        if (mn0Var != null && az9.H3(mn0Var.b) && k09.B(editable)) {
            pw9 pw9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = pw9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((pw9Var.getTextSize() * 0.85f) / 1.2f));
            for (p24 p24Var : (p24[]) editable.getSpans(0, editable.length(), p24.class)) {
                p24Var.b = 0.85f;
            }
            for (co coVar : (co[]) editable.getSpans(0, editable.length(), co.class)) {
                coVar.replaceFontMetrics(fontMetricsInt);
                coVar.setSize(max);
            }
        }
    }

    public final void F() {
        s2a s2aVar;
        int i;
        int i2;
        mn0 mn0Var = this.y;
        if (mn0Var != null && mn0Var.c > 0 && (s2aVar = this.H) != null) {
            int b = ((jy9) s2aVar).b(mn0Var);
            int a = ((jy9) this.H).a(this.y);
            mn0 mn0Var2 = this.y;
            if (mn0Var2.n) {
                if (mn0Var2.l <= 0) {
                    b = 0;
                } else {
                    b = cn.M(((i2 - 1) << 4) + 10);
                }
            }
            mn0 mn0Var3 = this.y;
            if (mn0Var3.o) {
                if (mn0Var3.m <= 0) {
                    a = 0;
                } else {
                    a = cn.M(((i - 1) << 4) + 10);
                }
            }
            if (b != getPaddingTop() || a != getPaddingBottom()) {
                setPadding(getPaddingLeft(), b, getPaddingRight(), a);
            }
        }
    }

    public final void G() {
        mn0 mn0Var = this.y;
        pw9 pw9Var = this.f;
        pw9 pw9Var2 = this.h;
        if (mn0Var != null && n(mn0Var.b) && (pw9Var.length() > 0 || pw9Var2.length() > 0)) {
            if (pw9Var2.getVisibility() != 0) {
                pw9Var2.setVisibility(0);
                requestLayout();
            }
        } else if (pw9Var2.getVisibility() != 8) {
            if (pw9Var2.isFocused()) {
                pw9Var.requestFocus();
            }
            pw9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        pw9 pw9Var = this.f;
        if (pw9Var.getText() != null) {
            Editable text = pw9Var.getText();
            int i2 = -1;
            if (m() && ((TL_iv.pageBlockBlockquote) this.y.b).collapsed && (layout = pw9Var.getLayout()) != null && layout.getLineCount() > 3 && (lineStart = layout.getLineStart(3)) < (i = text.length())) {
                i2 = lineStart;
            } else {
                i = -1;
            }
            if (i2 == this.U && i == this.V) {
                return;
            }
            this.W = true;
            try {
                um umVar = this.T;
                if (umVar != null) {
                    text.removeSpan(umVar);
                }
                if (i2 >= 0) {
                    um umVar2 = this.T;
                    if (umVar2 == null) {
                        umVar2 = new um(this, (byte) 2);
                        this.T = umVar2;
                    }
                    text.setSpan(umVar2, i2, i, 33);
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
        pw9 pw9Var = this.h;
        if (pw9Var != null) {
            pw9Var.updateColors();
        }
        int i = d7c.A6;
        z6c z6cVar = this.a;
        this.d.setTextColor(d7c.u0(i, z6cVar));
        if (this.O != null) {
            int u0 = d7c.u0(d7c.xi, z6cVar);
            Drawable drawable = this.O;
            if (drawable != this.a0 || u0 != this.b0) {
                this.a0 = drawable;
                this.b0 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        sr9 sr9Var = this.N;
        if (sr9Var != null) {
            clf.a(sr9Var, z6cVar);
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
            cn.F2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = d7c.c6;
            f8c.R(linearLayout3, d7c.W(d7c.u0(i, this.a), cn.M(3.0f), cn.M(3.0f)), null, f8c.M(i), this.a);
            this.s.setPadding(cn.M(6.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
            addView(this.s, eff.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, eff.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(2131230877);
            this.s.addView(this.x, eff.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            c39 c39Var = ap2.a;
            synchronized (c39Var.a) {
                if (!c39Var.f) {
                    c39Var.b.execute(new x29(c39Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new n2a(this, (byte) 1));
            this.s.setOnLongClickListener(new Object());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = d7c.A6;
        int u0 = d7c.u0(i2, this.a);
        float f2 = 0.75f;
        if (TextUtils.isEmpty(str)) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        d7c.q1(f, u0);
        if (TextUtils.isEmpty(str)) {
            f2 = 0.5f;
        }
        b8c K = f8c.K(f2, i2);
        ImageView imageView2 = this.x;
        z6c z6cVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f3 = K.d;
        int P = f8c.P(i3, -1, 2, f3, z6cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        f8c.N(imageView2, 5, i3, -1, 2, f3, z6cVar, P, porterDuffColorFilter).h = mode;
        f8c.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(uo6.M0(2131753970, null));
        } else {
            textView2.setText(nh7.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        Typeface typeface;
        mn0 mn0Var = this.y;
        boolean z = false;
        if (mn0Var != null && mn0Var.d > 0) {
            pw9 pw9Var = this.f;
            if (pw9Var.length() > 0 && (pw9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        if (z) {
            typeface = cn.o();
        } else {
            typeface = null;
        }
        this.d.setTypeface(typeface);
        mn0 mn0Var2 = this.y;
        if (mn0Var2 != null && mn0Var2.d > 0) {
            a(mn0Var2);
        }
    }

    public final void a(mn0 mn0Var) {
        int i;
        int d;
        int i2;
        mn0 mn0Var2;
        int i3;
        String j;
        int i4 = mn0Var.c;
        a79 a79Var = this.e;
        w8 w8Var = this.d;
        View view = this.c;
        if (i4 <= 0) {
            view.setVisibility(8);
            w8Var.setVisibility(8);
            a79Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = cn.M(24.0f) * (i4 - 1);
        view.setLayoutParams(layoutParams);
        if (i4 > 1) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (mn0Var.e) {
            w8Var.setVisibility(8);
            a79Var.setVisibility(0);
            ((CheckBoxBase) a79Var.b).f(-1, mn0Var.f, false);
            return;
        }
        a79Var.setVisibility(8);
        w8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) w8Var.getLayoutParams();
        if (mn0Var.d == 0) {
            d = cn.M(18.0f);
        } else {
            s2a s2aVar = this.H;
            if (s2aVar != null) {
                TextPaint paint = w8Var.getPaint();
                ArrayList arrayList = ((jy9) s2aVar).a.w3;
                int indexOf = arrayList.indexOf(mn0Var);
                if (indexOf >= 0 && (i2 = mn0Var.c) > 0 && mn0Var.d > 0) {
                    int i5 = indexOf;
                    while (i5 > 0) {
                        mn0 mn0Var3 = (mn0) arrayList.get(i5 - 1);
                        int i6 = mn0Var3.c;
                        if (i6 < i2 || (i6 == i2 && mn0Var3.d <= 0)) {
                            break;
                        }
                        i5--;
                    }
                    int i7 = indexOf + 1;
                    while (i7 < arrayList.size() && (i3 = (mn0Var2 = (mn0) arrayList.get(i7)).c) >= i2 && (i3 != i2 || mn0Var2.d > 0)) {
                        i7++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(cn.o());
                    float f = 0.0f;
                    while (i5 < i7) {
                        mn0 mn0Var4 = (mn0) arrayList.get(i5);
                        if (mn0Var4.c == i2 && mn0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(mn0Var4.d + "."));
                        }
                        i5++;
                    }
                    d = jz6.d(10.0f, (int) Math.ceil(f), cn.M(28.0f));
                } else {
                    d = jz6.d(10.0f, (int) Math.ceil(paint.measureText(bxb.j(new StringBuilder(), mn0Var.d, "."))), cn.M(28.0f));
                }
            } else {
                int M = cn.M(28.0f);
                TextPaint paint3 = w8Var.getPaint();
                d = jz6.d(10.0f, (int) Math.ceil(paint3.measureText(mn0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != d) {
            layoutParams2.width = d;
            w8Var.setLayoutParams(layoutParams2);
        }
        if (mn0Var.d == 0) {
            j = "";
        } else {
            j = bxb.j(new StringBuilder(), mn0Var.d, ".");
        }
        w8Var.setText(j);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.xi));
    }

    public final void d(defpackage.mn0 r27, defpackage.s2a r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v2a.d(mn0, s2a, boolean):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v2a.dispatchDraw(android.graphics.Canvas):void");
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
                        s2a s2aVar = this.H;
                        if (s2aVar != null) {
                            az9 az9Var = ((jy9) s2aVar).a;
                            ox9 ox9Var = az9Var.U3;
                            if (ox9Var != null) {
                                ox9Var.g();
                            }
                            az9Var.s3.onContentChanged();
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
        ok4 ok4Var;
        int M;
        boolean z;
        if (j()) {
            pw9 pw9Var = this.h;
            if (pw9Var.getVisibility() == 0 && (layout = pw9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.P == null) {
                    this.P = new ok4(this);
                }
                boolean z2 = true;
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + pw9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + pw9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + pw9Var.getPaddingTop() + measuredHeight;
                int M2 = cn.M(3.333f);
                this.P.getClass();
                float z3 = jz6.z(16.0f, i, M2) - ((cn.M(23.66f) + ok4Var.a) + (cn.M(3.333f) << 1));
                this.P.getClass();
                int i3 = i2 - M2;
                float M3 = i3 - cn.M(17.66f);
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
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + cn.M(4.0f)) + M) + M2) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        mn0 mn0Var = this.y;
        if (mn0Var != null) {
            h(mn0Var.b);
        }
        pw9 pw9Var = this.h;
        if (pw9Var.getVisibility() != 0) {
            pw9Var.setVisibility(0);
            requestLayout();
        }
        pw9Var.P();
        pw9Var.setSelection(pw9Var.length());
    }

    @Override
    public final void g(ArrayList arrayList) {
        Layout layout;
        pw9 pw9Var = this.f;
        Layout layout2 = pw9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new x1a(layout2, pw9Var.getPaddingLeft() + pw9Var.getLeft() + linearLayout.getLeft(), pw9Var.getPaddingTop() + pw9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        pw9 pw9Var2 = this.h;
        if (pw9Var2.getVisibility() == 0 && (layout = pw9Var2.getLayout()) != null) {
            arrayList.add(new x1a(layout, pw9Var2.getPaddingLeft() + pw9Var2.getLeft(), pw9Var2.getPaddingTop() + pw9Var2.getTop(), (byte) 2));
        }
    }

    public pw9 getAuthorEditText() {
        return this.h;
    }

    public pw9 getEditText() {
        return this.f;
    }

    public mn0 getRow() {
        return this.y;
    }

    public ev4 getStyleDelegate() {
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
        mn0 mn0Var = this.y;
        if (mn0Var != null && (mn0Var.b instanceof TL_iv.pageBlockBlockquote)) {
            return true;
        }
        return false;
    }

    public final void o(boolean z) {
        s2a s2aVar;
        this.f.setHint(getHint());
        if (!z && (s2aVar = this.H) != null) {
            ((jy9) s2aVar).a.s3.i(this, null);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        pw9 pw9Var = this.h;
        if (pw9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        pw9Var.layout(paddingLeft, measuredHeight, pw9Var.getMeasuredWidth() + paddingLeft, pw9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        pw9 pw9Var = this.h;
        if (pw9Var.getVisibility() == 8) {
            this.S = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        pw9Var.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
        int measuredHeight = linearLayout.getMeasuredHeight() + getPaddingTop();
        int paddingBottom = getPaddingBottom() + pw9Var.getMeasuredHeight() + measuredHeight;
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
            if (getBackground() instanceof hx9) {
                ((hx9) getBackground()).a(d7c.u0(d7c.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void v() {
        mn0 mn0Var = this.y;
        if (mn0Var != null && n(mn0Var.b)) {
            TL_iv.PageBlock pageBlock = this.y.b;
            TL_iv.RichText f = x2a.f(this.h.getText());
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
            ok4 ok4Var = this.P;
            if (ok4Var != null) {
                if (drawable != ((jp) ok4Var.e) && drawable != ((ii9) ok4Var.f)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void w() {
        mn0 mn0Var = this.y;
        if (mn0Var != null) {
            b(mn0Var.b, this.f.getText());
        }
    }
}
