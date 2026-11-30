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
public final class so9 extends FrameLayout implements hqb, pob {
    public po9 E;
    public boolean F;
    public boolean G;
    public nj9 H;
    public String I;
    public int J;
    public id9 K;
    public Drawable L;
    public vc4 M;
    public final RectF N;
    public boolean O;
    public int P;
    public yk Q;
    public int R;
    public int S;
    public boolean T;
    public Drawable U;
    public int V;
    public boolean W;
    public final kqb a;
    public final Paint a0;
    public final LinearLayout b;
    public final View c;
    public final t8 d;
    public final vs8 e;
    public final mi9 f;
    public final mi9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public mk0 y;

    public so9(Context context, kqb kqbVar) {
        super(context);
        this.r = new ArrayList();
        this.N = new RectF();
        this.R = -1;
        this.S = -1;
        this.a0 = new Paint(1);
        this.a = kqbVar;
        setPadding(gl.M(16.0f), gl.M(5.0f), gl.M(16.0f), gl.M(4.66f));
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
        t8Var.setPaddingRelative(gl.M(6.0f), 0, 0, 0);
        t8Var.setSingleLine(true);
        t8Var.setIncludeFontPadding(false);
        t8Var.setTextSize(1, 16.0f);
        linearLayout.addView(t8Var, que.o(18, -2));
        vs8 vs8Var = new vs8(context, kqbVar);
        this.e = vs8Var;
        vs8Var.setVisibility(8);
        vs8Var.setOnClickListener(new ko9(this, (byte) 0));
        linearLayout.addView(vs8Var, que.o(18, -2));
        mi9 mi9Var = new mi9(context, kqbVar);
        this.f = mi9Var;
        mi9Var.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        mi9Var.setListener(new no9(this));
        mi9Var.setDelegate(new fu3(this) {
            public final so9 b;

            {
                this.b = this;
            }

            @Override
            public final void c() {
                byte b = r2;
                so9 so9Var = this.b;
                switch (b) {
                    case 0:
                        if (!so9Var.T && so9Var.y != null) {
                            so9Var.K();
                            so9.b(so9Var.y.b, so9Var.f.getText());
                            po9 po9Var = so9Var.E;
                            if (po9Var != null) {
                                ((hk9) po9Var).a.Z3();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (so9Var.y != null) {
                            so9Var.v();
                            po9 po9Var2 = so9Var.E;
                            if (po9Var2 != null) {
                                ((hk9) po9Var2).a.Z3();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        mi9Var.setOnFocusChangeListener(new ts0(this, (byte) 17));
        linearLayout.addView(mi9Var, que.l(1.0f, 0, -2));
        addView(linearLayout, que.e(-1, -2, 51));
        mi9 mi9Var2 = new mi9(context, kqbVar);
        this.h = mi9Var2;
        mi9Var2.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(1.0f));
        mi9Var2.setAllowNewlines(false);
        mi9Var2.setInputType(147457);
        mi9Var2.setListener(new oo9(this));
        mi9Var2.setDelegate(new fu3(this) {
            public final so9 b;

            {
                this.b = this;
            }

            @Override
            public final void c() {
                byte b = r2;
                so9 so9Var = this.b;
                switch (b) {
                    case 0:
                        if (!so9Var.T && so9Var.y != null) {
                            so9Var.K();
                            so9.b(so9Var.y.b, so9Var.f.getText());
                            po9 po9Var = so9Var.E;
                            if (po9Var != null) {
                                ((hk9) po9Var).a.Z3();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (so9Var.y != null) {
                            so9Var.v();
                            po9 po9Var2 = so9Var.E;
                            if (po9Var2 != null) {
                                ((hk9) po9Var2).a.Z3();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        mi9Var2.setVisibility(8);
        addView(mi9Var2, que.e(-1, -2, 51));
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
        pageBlock.text = uo9.f(charSequence);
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
        mk0 mk0Var = this.y;
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                if (mk0Var.p) {
                    i = 2131753999;
                } else {
                    i = 2131754015;
                }
                return sc6.M0(i, null);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return sc6.M0(2131754014, null);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                    return sc6.M0(2131754013, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                    return sc6.M0(2131754012, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                    return sc6.M0(2131754011, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                    return sc6.M0(2131754010, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    return sc6.M0(2131754004, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    return sc6.M0(2131754001, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    return sc6.M0(2131754001, null);
                }
                if (mk0Var.q) {
                    return sc6.M0(2131754000, null);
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

    public static boolean j(mi9 mi9Var, int i, int i2, int i3, int i4) {
        if (mi9Var.length() != 0 || i3 < i || i3 > mi9Var.getWidth() + i || i4 < i2 || i4 > mi9Var.getHeight() + i2) {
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

    public static ro9 q(mk0 mk0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str != null && mk0Var != null) {
            String trim = str.trim();
            int i3 = 2;
            if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
                return new ro9(new TL_iv.pageBlockDivider(), 0, 0);
            }
            String lowerCase = trim.toLowerCase();
            if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
                return new ro9(u(charAt - '0'), mk0Var.c, mk0Var.d);
            }
            if (!lowerCase.equals("/code") && !lowerCase.equals("/pre") && !lowerCase.equals("/preformatted")) {
                if (lowerCase.equals("/footer")) {
                    return new ro9(new TL_iv.pageBlockFooter(), 0, 0);
                }
                if (!lowerCase.equals("/quote") && !lowerCase.equals("/blockquote")) {
                    if (lowerCase.equals("/pullquote")) {
                        TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                        pageblockpullquote.caption = new TL_iv.textEmpty();
                        return new ro9(pageblockpullquote, 0, 0);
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
                                return new ro9(t(i3, i), 0, 0);
                            }
                        }
                        i = 2;
                        return new ro9(t(i3, i), 0, 0);
                    } else {
                        return null;
                    }
                }
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new ro9(pageblockblockquote, 0, 0);
            }
            return new ro9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static ro9 r(mk0 mk0Var, String str) {
        int length;
        boolean z;
        char charAt;
        if (mk0Var != null && str != null && (length = str.length()) >= 2) {
            int i = length - 1;
            if (str.charAt(i) == ' ') {
                TL_iv.PageBlock pageBlock = mk0Var.b;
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
                        return new ro9(u(i2), mk0Var.c, mk0Var.d);
                    }
                    return null;
                } else if (z2) {
                    if (mk0Var.c == 0 && length == 2) {
                        char charAt2 = str.charAt(0);
                        if (charAt2 != '-' && charAt2 != '*' && charAt2 != '+') {
                            if (charAt2 == '|') {
                                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                                pageblockblockquote.caption = new TL_iv.textEmpty();
                                return new ro9(pageblockblockquote, 0, 0);
                            }
                        } else {
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            c(pageblockparagraph, "");
                            return new ro9(pageblockparagraph, 1, 0);
                        }
                    }
                    if (mk0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
                        return s(false);
                    }
                    if (mk0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
                        char charAt3 = str.charAt(1);
                        if (charAt3 == ' ') {
                            return s(false);
                        }
                        if (charAt3 == 'x' || charAt3 == 'X') {
                            return s(true);
                        }
                    }
                    if (mk0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
                        TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                        c(pageblockparagraph2, "");
                        return new ro9(pageblockparagraph2, 1, 1);
                    } else if (mk0Var.c == 0 && length == 4) {
                        char charAt4 = str.charAt(0);
                        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
                            return new ro9(new TL_iv.pageBlockDivider(), 0, 0);
                        }
                        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
                            return new ro9(new TL_iv.pageBlockPreformatted(), 0, 0);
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

    public static ro9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new ro9(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(plb.f());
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

    public static boolean x(mi9 mi9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = mi9Var.getLayout();
        if (layout != null && mi9Var.length() != 0) {
            int paddingLeft = i3 - (mi9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (mi9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = gl.M(24.0f);
                int max = Math.max(0, (mi9Var.getWidth() - mi9Var.getPaddingLeft()) - mi9Var.getPaddingRight());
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
        return uo9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return uo9.r(pageBlock.text, pageBlock, true);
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
        mk0 mk0Var = this.y;
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                nj9 nj9Var = new nj9(this, (byte) 1);
                this.H = nj9Var;
                postDelayed(nj9Var, 100L);
                return;
            }
        }
        this.J++;
        Editable text = this.f.getText();
        if (text != null) {
            for (ok2 ok2Var : (ok2[]) text.getSpans(0, text.length(), ok2.class)) {
                text.removeSpan(ok2Var);
            }
        }
        this.I = null;
    }

    public final void C(uh9 uh9Var) {
        if (this.E != null && this.y != null && uh9Var != null) {
            List<String> list = uh9Var.c;
            if (!list.isEmpty()) {
                for (String str : list) {
                    int p = p(str);
                    if (p != 0) {
                        ((hk9) this.E).c(this.y, p);
                        return;
                    }
                    ro9 q = q(this.y, str);
                    if (q == null) {
                        q = r(this.y, me4.o(str, " "));
                        continue;
                    }
                    if (q != null) {
                        ((hk9) this.E).d(this.y, q.a, q.b, q.c, q.d, q.e);
                        return;
                    }
                }
            }
        }
    }

    public final void D(Editable editable) {
        gm[] gmVarArr;
        mk0 mk0Var = this.y;
        if (mk0Var != null && xk9.B3(mk0Var.b) && km8.A(editable)) {
            mi9 mi9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = mi9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((mi9Var.getTextSize() * 0.85f) / 1.2f));
            for (vv3 vv3Var : (vv3[]) editable.getSpans(0, editable.length(), vv3.class)) {
                vv3Var.b = 0.85f;
            }
            for (gm gmVar : (gm[]) editable.getSpans(0, editable.length(), gm.class)) {
                gmVar.replaceFontMetrics(fontMetricsInt);
                gmVar.setSize(max);
            }
        }
    }

    public final void F() {
        po9 po9Var;
        int i;
        int i2;
        mk0 mk0Var = this.y;
        if (mk0Var != null && mk0Var.c > 0 && (po9Var = this.E) != null) {
            int b = ((hk9) po9Var).b(mk0Var);
            int a = ((hk9) this.E).a(this.y);
            mk0 mk0Var2 = this.y;
            if (mk0Var2.n) {
                if (mk0Var2.l <= 0) {
                    b = 0;
                } else {
                    b = gl.M(((i2 - 1) << 4) + 10);
                }
            }
            mk0 mk0Var3 = this.y;
            if (mk0Var3.o) {
                if (mk0Var3.m <= 0) {
                    a = 0;
                } else {
                    a = gl.M(((i - 1) << 4) + 10);
                }
            }
            if (b != getPaddingTop() || a != getPaddingBottom()) {
                setPadding(getPaddingLeft(), b, getPaddingRight(), a);
            }
        }
    }

    public final void G() {
        mk0 mk0Var = this.y;
        mi9 mi9Var = this.f;
        mi9 mi9Var2 = this.h;
        if (mk0Var != null && n(mk0Var.b) && (mi9Var.length() > 0 || mi9Var2.length() > 0)) {
            if (mi9Var2.getVisibility() != 0) {
                mi9Var2.setVisibility(0);
                requestLayout();
            }
        } else if (mi9Var2.getVisibility() != 8) {
            if (mi9Var2.isFocused()) {
                mi9Var.requestFocus();
            }
            mi9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        mi9 mi9Var = this.f;
        if (mi9Var.getText() != null) {
            Editable text = mi9Var.getText();
            int i2 = -1;
            if (m() && ((TL_iv.pageBlockBlockquote) this.y.b).collapsed && (layout = mi9Var.getLayout()) != null && layout.getLineCount() > 3 && (lineStart = layout.getLineStart(3)) < (i = text.length())) {
                i2 = lineStart;
            } else {
                i = -1;
            }
            if (i2 == this.R && i == this.S) {
                return;
            }
            this.T = true;
            try {
                yk ykVar = this.Q;
                if (ykVar != null) {
                    text.removeSpan(ykVar);
                }
                if (i2 >= 0) {
                    yk ykVar2 = this.Q;
                    if (ykVar2 == null) {
                        ykVar2 = new yk(this, (byte) 2);
                        this.Q = ykVar2;
                    }
                    text.setSpan(ykVar2, i2, i, 33);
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
        mi9 mi9Var = this.h;
        if (mi9Var != null) {
            mi9Var.updateColors();
        }
        int i = pqb.G6;
        kqb kqbVar = this.a;
        this.d.setTextColor(pqb.v0(i, kqbVar));
        if (this.L != null) {
            int v0 = pqb.v0(pqb.Fi, kqbVar);
            Drawable drawable = this.L;
            if (drawable != this.U || v0 != this.V) {
                this.U = drawable;
                this.V = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
        }
        id9 id9Var = this.K;
        if (id9Var != null) {
            l0f.a(id9Var, kqbVar);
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
            gl.C2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = pqb.i6;
            nrb.R(linearLayout3, pqb.Y(pqb.v0(i, this.a), gl.M(3.0f), gl.M(3.0f)), null, nrb.M(i), this.a);
            this.s.setPadding(gl.M(6.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
            addView(this.s, que.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, que.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(2131230876);
            this.s.addView(this.x, que.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            bp8 bp8Var = vk2.a;
            synchronized (bp8Var.a) {
                if (!bp8Var.f) {
                    bp8Var.b.execute(new wo8(bp8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new ko9(this, (byte) 1));
            this.s.setOnLongClickListener(new Object());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = pqb.G6;
        int v0 = pqb.v0(i2, this.a);
        float f2 = 0.75f;
        if (TextUtils.isEmpty(str)) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        pqb.p1(f, v0);
        if (TextUtils.isEmpty(str)) {
            f2 = 0.5f;
        }
        jrb K = nrb.K(f2, i2);
        ImageView imageView2 = this.x;
        kqb kqbVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f3 = K.d;
        int P = nrb.P(i3, -1, 2, f3, kqbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        nrb.N(imageView2, 5, i3, -1, 2, f3, kqbVar, P, porterDuffColorFilter).h = mode;
        nrb.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(sc6.M0(2131754002, null));
        } else {
            textView2.setText(v57.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        Typeface typeface;
        mk0 mk0Var = this.y;
        boolean z = false;
        if (mk0Var != null && mk0Var.d > 0) {
            mi9 mi9Var = this.f;
            if (mi9Var.length() > 0 && (mi9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        if (z) {
            typeface = gl.o();
        } else {
            typeface = null;
        }
        this.d.setTypeface(typeface);
        mk0 mk0Var2 = this.y;
        if (mk0Var2 != null && mk0Var2.d > 0) {
            a(mk0Var2);
        }
    }

    public final void a(mk0 mk0Var) {
        int i;
        int e;
        int i2;
        mk0 mk0Var2;
        int i3;
        String l;
        int i4 = mk0Var.c;
        vs8 vs8Var = this.e;
        t8 t8Var = this.d;
        View view = this.c;
        if (i4 <= 0) {
            view.setVisibility(8);
            t8Var.setVisibility(8);
            vs8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = gl.M(24.0f) * (i4 - 1);
        view.setLayoutParams(layoutParams);
        if (i4 > 1) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (mk0Var.e) {
            t8Var.setVisibility(8);
            vs8Var.setVisibility(0);
            ((CheckBoxBase) vs8Var.b).f(-1, mk0Var.f, false);
            return;
        }
        vs8Var.setVisibility(8);
        t8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) t8Var.getLayoutParams();
        if (mk0Var.d == 0) {
            e = gl.M(18.0f);
        } else {
            po9 po9Var = this.E;
            if (po9Var != null) {
                TextPaint paint = t8Var.getPaint();
                ArrayList arrayList = ((hk9) po9Var).a.t3;
                int indexOf = arrayList.indexOf(mk0Var);
                if (indexOf >= 0 && (i2 = mk0Var.c) > 0 && mk0Var.d > 0) {
                    int i5 = indexOf;
                    while (i5 > 0) {
                        mk0 mk0Var3 = (mk0) arrayList.get(i5 - 1);
                        int i6 = mk0Var3.c;
                        if (i6 < i2 || (i6 == i2 && mk0Var3.d <= 0)) {
                            break;
                        }
                        i5--;
                    }
                    int i7 = indexOf + 1;
                    while (i7 < arrayList.size() && (i3 = (mk0Var2 = (mk0) arrayList.get(i7)).c) >= i2 && (i3 != i2 || mk0Var2.d > 0)) {
                        i7++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(gl.o());
                    float f = 0.0f;
                    while (i5 < i7) {
                        mk0 mk0Var4 = (mk0) arrayList.get(i5);
                        if (mk0Var4.c == i2 && mk0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(mk0Var4.d + "."));
                        }
                        i5++;
                    }
                    e = uv6.e(10.0f, (int) Math.ceil(f), gl.M(28.0f));
                } else {
                    e = uv6.e(10.0f, (int) Math.ceil(paint.measureText(ck9.l(new StringBuilder(), mk0Var.d, "."))), gl.M(28.0f));
                }
            } else {
                int M = gl.M(28.0f);
                TextPaint paint3 = t8Var.getPaint();
                e = uv6.e(10.0f, (int) Math.ceil(paint3.measureText(mk0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            t8Var.setLayoutParams(layoutParams2);
        }
        if (mk0Var.d == 0) {
            l = "";
        } else {
            l = ck9.l(new StringBuilder(), mk0Var.d, ".");
        }
        t8Var.setText(l);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Fi));
    }

    public final void d(defpackage.mk0 r27, defpackage.po9 r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so9.d(mk0, po9, boolean):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so9.dispatchDraw(android.graphics.Canvas):void");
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
                        po9 po9Var = this.E;
                        if (po9Var != null) {
                            xk9 xk9Var = ((hk9) po9Var).a;
                            kj9 kj9Var = xk9Var.R3;
                            if (kj9Var != null) {
                                kj9Var.g();
                            }
                            xk9Var.p3.onContentChanged();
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
        vc4 vc4Var;
        int M;
        boolean z;
        if (i()) {
            mi9 mi9Var = this.h;
            if (mi9Var.getVisibility() == 0 && (layout = mi9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.M == null) {
                    this.M = new vc4(this);
                }
                boolean z2 = true;
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + mi9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + mi9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + mi9Var.getPaddingTop() + measuredHeight;
                int M2 = gl.M(3.333f);
                this.M.getClass();
                float x = uv6.x(16.0f, i, M2) - ((gl.M(23.66f) + vc4Var.a) + (gl.M(3.333f) << 1));
                this.M.getClass();
                int i3 = i2 - M2;
                float M3 = i3 - gl.M(17.66f);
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
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + gl.M(4.0f)) + M) + M2) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        mk0 mk0Var = this.y;
        if (mk0Var != null) {
            g(mk0Var.b);
        }
        mi9 mi9Var = this.h;
        if (mi9Var.getVisibility() != 0) {
            mi9Var.setVisibility(0);
            requestLayout();
        }
        mi9Var.O();
        mi9Var.setSelection(mi9Var.length());
    }

    public mi9 getAuthorEditText() {
        return this.h;
    }

    public mi9 getEditText() {
        return this.f;
    }

    public mk0 getRow() {
        return this.y;
    }

    public hn4 getStyleDelegate() {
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
        mi9 mi9Var = this.f;
        Layout layout2 = mi9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new un9(layout2, mi9Var.getPaddingLeft() + mi9Var.getLeft() + linearLayout.getLeft(), mi9Var.getPaddingTop() + mi9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        mi9 mi9Var2 = this.h;
        if (mi9Var2.getVisibility() == 0 && (layout = mi9Var2.getLayout()) != null) {
            arrayList.add(new un9(layout, mi9Var2.getPaddingLeft() + mi9Var2.getLeft(), mi9Var2.getPaddingTop() + mi9Var2.getTop(), (byte) 2));
        }
    }

    public final boolean l() {
        if (this.h.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        mk0 mk0Var = this.y;
        if (mk0Var != null && (mk0Var.b instanceof TL_iv.pageBlockBlockquote)) {
            return true;
        }
        return false;
    }

    public final void o(boolean z) {
        po9 po9Var;
        this.f.setHint(getHint());
        if (!z && (po9Var = this.E) != null) {
            ((hk9) po9Var).a.p3.b(this, null);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        mi9 mi9Var = this.h;
        if (mi9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        mi9Var.layout(paddingLeft, measuredHeight, mi9Var.getMeasuredWidth() + paddingLeft, mi9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        mi9 mi9Var = this.h;
        if (mi9Var.getVisibility() == 8) {
            this.P = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        mi9Var.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
        int measuredHeight = linearLayout.getMeasuredHeight() + getPaddingTop();
        int paddingBottom = getPaddingBottom() + mi9Var.getMeasuredHeight() + measuredHeight;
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
            if (getBackground() instanceof dj9) {
                ((dj9) getBackground()).a(pqb.v0(pqb.d6, this.a));
                invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void v() {
        mk0 mk0Var = this.y;
        if (mk0Var != null && n(mk0Var.b)) {
            TL_iv.PageBlock pageBlock = this.y.b;
            TL_iv.RichText f = uo9.f(this.h.getText());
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
            vc4 vc4Var = this.M;
            if (vc4Var != null) {
                if (drawable != ((gn) vc4Var.e) && drawable != ((w39) vc4Var.f)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void w() {
        mk0 mk0Var = this.y;
        if (mk0Var != null) {
            b(mk0Var.b, this.f.getText());
        }
    }
}
