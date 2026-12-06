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
public final class kt9 extends FrameLayout implements kvb, stb {
    public ht9 E;
    public boolean F;
    public boolean G;
    public fo9 H;
    public String I;
    public int J;
    public ai9 K;
    public Drawable L;
    public ff4 M;
    public final RectF N;
    public boolean O;
    public int P;
    public ml Q;
    public int R;
    public int S;
    public boolean T;
    public Drawable U;
    public int V;
    public boolean W;
    public final nvb a;
    public final Paint a0;
    public final LinearLayout b;
    public final View c;
    public final v8 d;
    public final ox8 e;
    public final en9 f;
    public final en9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public ql0 y;

    public kt9(Context context, nvb nvbVar) {
        super(context);
        this.r = new ArrayList();
        this.N = new RectF();
        this.R = -1;
        this.S = -1;
        this.a0 = new Paint(1);
        this.a = nvbVar;
        setPadding(ul.M(16.0f), ul.M(5.0f), ul.M(16.0f), ul.M(4.66f));
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        View view = new View(context);
        this.c = view;
        linearLayout.addView(view, new LinearLayout.LayoutParams(0, -2));
        v8 v8Var = new v8(this, context);
        this.d = v8Var;
        v8Var.setGravity(8388627);
        v8Var.setPaddingRelative(ul.M(6.0f), 0, 0, 0);
        v8Var.setSingleLine(true);
        v8Var.setIncludeFontPadding(false);
        v8Var.setTextSize(1, 16.0f);
        linearLayout.addView(v8Var, n0f.o(18, -2));
        ox8 ox8Var = new ox8(context, nvbVar);
        this.e = ox8Var;
        ox8Var.setVisibility(8);
        ox8Var.setOnClickListener(new bt9(this, (byte) 0));
        linearLayout.addView(ox8Var, n0f.o(18, -2));
        en9 en9Var = new en9(context, nvbVar);
        this.f = en9Var;
        en9Var.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        en9Var.setListener(new ft9(this));
        en9Var.setDelegate(new dw3(this) {
            public final kt9 b;

            {
                this.b = this;
            }

            @Override
            public final void n() {
                byte b = r2;
                kt9 kt9Var = this.b;
                switch (b) {
                    case 0:
                        if (!kt9Var.T && kt9Var.y != null) {
                            kt9Var.K();
                            kt9.b(kt9Var.y.b, kt9Var.f.getText());
                            ht9 ht9Var = kt9Var.E;
                            if (ht9Var != null) {
                                ((yo9) ht9Var).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (kt9Var.y != null) {
                            kt9Var.v();
                            ht9 ht9Var2 = kt9Var.E;
                            if (ht9Var2 != null) {
                                ((yo9) ht9Var2).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        en9Var.setOnFocusChangeListener(new xt0(this, (byte) 17));
        linearLayout.addView(en9Var, n0f.l(1.0f, 0, -2));
        addView(linearLayout, n0f.e(-1, -2, 51));
        en9 en9Var2 = new en9(context, nvbVar);
        this.h = en9Var2;
        en9Var2.setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(1.0f));
        en9Var2.setAllowNewlines(false);
        en9Var2.setInputType(147457);
        en9Var2.setListener(new gt9(this));
        en9Var2.setDelegate(new dw3(this) {
            public final kt9 b;

            {
                this.b = this;
            }

            @Override
            public final void n() {
                byte b = r2;
                kt9 kt9Var = this.b;
                switch (b) {
                    case 0:
                        if (!kt9Var.T && kt9Var.y != null) {
                            kt9Var.K();
                            kt9.b(kt9Var.y.b, kt9Var.f.getText());
                            ht9 ht9Var = kt9Var.E;
                            if (ht9Var != null) {
                                ((yo9) ht9Var).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (kt9Var.y != null) {
                            kt9Var.v();
                            ht9 ht9Var2 = kt9Var.E;
                            if (ht9Var2 != null) {
                                ((yo9) ht9Var2).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        en9Var2.setVisibility(8);
        addView(en9Var2, n0f.e(-1, -2, 51));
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
        pageBlock.text = mt9.f(charSequence);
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
        ql0 ql0Var = this.y;
        if (ql0Var != null) {
            TL_iv.PageBlock pageBlock = ql0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                if (ql0Var.p) {
                    i = 2131753999;
                } else {
                    i = 2131754015;
                }
                return fg6.M0(i, null);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return fg6.M0(2131754014, null);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                    return fg6.M0(2131754013, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                    return fg6.M0(2131754012, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                    return fg6.M0(2131754011, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                    return fg6.M0(2131754010, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    return fg6.M0(2131754004, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    return fg6.M0(2131754001, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    return fg6.M0(2131754001, null);
                }
                if (ql0Var.q) {
                    return fg6.M0(2131754000, null);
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

    public static boolean k(en9 en9Var, int i, int i2, int i3, int i4) {
        if (en9Var.length() != 0 || i3 < i || i3 > en9Var.getWidth() + i || i4 < i2 || i4 > en9Var.getHeight() + i2) {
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

    public static jt9 q(ql0 ql0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str != null && ql0Var != null) {
            String trim = str.trim();
            int i3 = 2;
            if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
                return new jt9(new TL_iv.pageBlockDivider(), 0, 0);
            }
            String lowerCase = trim.toLowerCase();
            if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
                return new jt9(u(charAt - '0'), ql0Var.c, ql0Var.d);
            }
            if (!lowerCase.equals("/code") && !lowerCase.equals("/pre") && !lowerCase.equals("/preformatted")) {
                if (lowerCase.equals("/footer")) {
                    return new jt9(new TL_iv.pageBlockFooter(), 0, 0);
                }
                if (!lowerCase.equals("/quote") && !lowerCase.equals("/blockquote")) {
                    if (lowerCase.equals("/pullquote")) {
                        TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                        pageblockpullquote.caption = new TL_iv.textEmpty();
                        return new jt9(pageblockpullquote, 0, 0);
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
                                return new jt9(t(i3, i), 0, 0);
                            }
                        }
                        i = 2;
                        return new jt9(t(i3, i), 0, 0);
                    } else {
                        return null;
                    }
                }
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new jt9(pageblockblockquote, 0, 0);
            }
            return new jt9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static jt9 r(ql0 ql0Var, String str) {
        int length;
        boolean z;
        char charAt;
        if (ql0Var != null && str != null && (length = str.length()) >= 2) {
            int i = length - 1;
            if (str.charAt(i) == ' ') {
                TL_iv.PageBlock pageBlock = ql0Var.b;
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
                        return new jt9(u(i2), ql0Var.c, ql0Var.d);
                    }
                    return null;
                } else if (z2) {
                    if (ql0Var.c == 0 && length == 2) {
                        char charAt2 = str.charAt(0);
                        if (charAt2 != '-' && charAt2 != '*' && charAt2 != '+') {
                            if (charAt2 == '|') {
                                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                                pageblockblockquote.caption = new TL_iv.textEmpty();
                                return new jt9(pageblockblockquote, 0, 0);
                            }
                        } else {
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            c(pageblockparagraph, "");
                            return new jt9(pageblockparagraph, 1, 0);
                        }
                    }
                    if (ql0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
                        return s(false);
                    }
                    if (ql0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
                        char charAt3 = str.charAt(1);
                        if (charAt3 == ' ') {
                            return s(false);
                        }
                        if (charAt3 == 'x' || charAt3 == 'X') {
                            return s(true);
                        }
                    }
                    if (ql0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
                        TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                        c(pageblockparagraph2, "");
                        return new jt9(pageblockparagraph2, 1, 1);
                    } else if (ql0Var.c == 0 && length == 4) {
                        char charAt4 = str.charAt(0);
                        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
                            return new jt9(new TL_iv.pageBlockDivider(), 0, 0);
                        }
                        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
                            return new jt9(new TL_iv.pageBlockPreformatted(), 0, 0);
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

    public static jt9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new jt9(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(sqb.f());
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

    public static boolean x(en9 en9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = en9Var.getLayout();
        if (layout != null && en9Var.length() != 0) {
            int paddingLeft = i3 - (en9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (en9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = ul.M(24.0f);
                int max = Math.max(0, (en9Var.getWidth() - en9Var.getPaddingLeft()) - en9Var.getPaddingRight());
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
        return mt9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return mt9.r(pageBlock.text, pageBlock, true);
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
        ql0 ql0Var = this.y;
        if (ql0Var != null) {
            TL_iv.PageBlock pageBlock = ql0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                fo9 fo9Var = new fo9(this, (byte) 1);
                this.H = fo9Var;
                postDelayed(fo9Var, 100L);
                return;
            }
        }
        this.J++;
        Editable text = this.f.getText();
        if (text != null) {
            for (am2 am2Var : (am2[]) text.getSpans(0, text.length(), am2.class)) {
                text.removeSpan(am2Var);
            }
        }
        this.I = null;
    }

    public final void C(mm9 mm9Var) {
        if (this.E != null && this.y != null && mm9Var != null) {
            List<String> list = mm9Var.c;
            if (!list.isEmpty()) {
                for (String str : list) {
                    int p = p(str);
                    if (p != 0) {
                        ((yo9) this.E).c(this.y, p);
                        return;
                    }
                    jt9 q = q(this.y, str);
                    if (q == null) {
                        q = r(this.y, xg4.o(str, " "));
                        continue;
                    }
                    if (q != null) {
                        ((yo9) this.E).d(this.y, q.a, q.b, q.c, q.d, q.e);
                        return;
                    }
                }
            }
        }
    }

    public final void D(Editable editable) {
        um[] umVarArr;
        ql0 ql0Var = this.y;
        if (ql0Var != null && op9.F3(ql0Var.b) && er8.A(editable)) {
            en9 en9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = en9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((en9Var.getTextSize() * 0.85f) / 1.2f));
            for (vx3 vx3Var : (vx3[]) editable.getSpans(0, editable.length(), vx3.class)) {
                vx3Var.b = 0.85f;
            }
            for (um umVar : (um[]) editable.getSpans(0, editable.length(), um.class)) {
                umVar.replaceFontMetrics(fontMetricsInt);
                umVar.setSize(max);
            }
        }
    }

    public final void F() {
        ht9 ht9Var;
        int i;
        int i2;
        ql0 ql0Var = this.y;
        if (ql0Var != null && ql0Var.c > 0 && (ht9Var = this.E) != null) {
            int b = ((yo9) ht9Var).b(ql0Var);
            int a = ((yo9) this.E).a(this.y);
            ql0 ql0Var2 = this.y;
            if (ql0Var2.n) {
                if (ql0Var2.l <= 0) {
                    b = 0;
                } else {
                    b = ul.M(((i2 - 1) << 4) + 10);
                }
            }
            ql0 ql0Var3 = this.y;
            if (ql0Var3.o) {
                if (ql0Var3.m <= 0) {
                    a = 0;
                } else {
                    a = ul.M(((i - 1) << 4) + 10);
                }
            }
            if (b != getPaddingTop() || a != getPaddingBottom()) {
                setPadding(getPaddingLeft(), b, getPaddingRight(), a);
            }
        }
    }

    public final void G() {
        ql0 ql0Var = this.y;
        en9 en9Var = this.f;
        en9 en9Var2 = this.h;
        if (ql0Var != null && n(ql0Var.b) && (en9Var.length() > 0 || en9Var2.length() > 0)) {
            if (en9Var2.getVisibility() != 0) {
                en9Var2.setVisibility(0);
                requestLayout();
            }
        } else if (en9Var2.getVisibility() != 8) {
            if (en9Var2.isFocused()) {
                en9Var.requestFocus();
            }
            en9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        en9 en9Var = this.f;
        if (en9Var.getText() != null) {
            Editable text = en9Var.getText();
            int i2 = -1;
            if (m() && ((TL_iv.pageBlockBlockquote) this.y.b).collapsed && (layout = en9Var.getLayout()) != null && layout.getLineCount() > 3 && (lineStart = layout.getLineStart(3)) < (i = text.length())) {
                i2 = lineStart;
            } else {
                i = -1;
            }
            if (i2 == this.R && i == this.S) {
                return;
            }
            this.T = true;
            try {
                ml mlVar = this.Q;
                if (mlVar != null) {
                    text.removeSpan(mlVar);
                }
                if (i2 >= 0) {
                    ml mlVar2 = this.Q;
                    if (mlVar2 == null) {
                        mlVar2 = new ml(this, (byte) 2);
                        this.Q = mlVar2;
                    }
                    text.setSpan(mlVar2, i2, i, 33);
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
        en9 en9Var = this.h;
        if (en9Var != null) {
            en9Var.updateColors();
        }
        int i = svb.G6;
        nvb nvbVar = this.a;
        this.d.setTextColor(svb.w0(i, nvbVar));
        if (this.L != null) {
            int w0 = svb.w0(svb.Di, nvbVar);
            Drawable drawable = this.L;
            if (drawable != this.U || w0 != this.V) {
                this.U = drawable;
                this.V = w0;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
        }
        ai9 ai9Var = this.K;
        if (ai9Var != null) {
            l6f.a(ai9Var, nvbVar);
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
            ul.D2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = svb.i6;
            qwb.R(linearLayout3, svb.Y(svb.w0(i, this.a), ul.M(3.0f), ul.M(3.0f)), null, qwb.M(i), this.a);
            this.s.setPadding(ul.M(6.0f), ul.M(2.0f), ul.M(2.0f), ul.M(2.0f));
            addView(this.s, n0f.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, n0f.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(2131230876);
            this.s.addView(this.x, n0f.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            tt8 tt8Var = hm2.a;
            synchronized (tt8Var.a) {
                if (!tt8Var.f) {
                    tt8Var.b.execute(new ot8(tt8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new bt9(this, (byte) 1));
            this.s.setOnLongClickListener(new Object());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = svb.G6;
        int w0 = svb.w0(i2, this.a);
        float f2 = 0.75f;
        if (TextUtils.isEmpty(str)) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        svb.r1(f, w0);
        if (TextUtils.isEmpty(str)) {
            f2 = 0.5f;
        }
        mwb K = qwb.K(f2, i2);
        ImageView imageView2 = this.x;
        nvb nvbVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f3 = K.d;
        int P = qwb.P(i3, -1, 2, f3, nvbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        qwb.N(imageView2, 5, i3, -1, 2, f3, nvbVar, P, porterDuffColorFilter).h = mode;
        qwb.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(fg6.M0(2131754002, null));
        } else {
            textView2.setText(h97.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        Typeface typeface;
        ql0 ql0Var = this.y;
        boolean z = false;
        if (ql0Var != null && ql0Var.d > 0) {
            en9 en9Var = this.f;
            if (en9Var.length() > 0 && (en9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        if (z) {
            typeface = ul.o();
        } else {
            typeface = null;
        }
        this.d.setTypeface(typeface);
        ql0 ql0Var2 = this.y;
        if (ql0Var2 != null && ql0Var2.d > 0) {
            a(ql0Var2);
        }
    }

    public final void a(ql0 ql0Var) {
        int i;
        int e;
        int i2;
        ql0 ql0Var2;
        int i3;
        String l;
        int i4 = ql0Var.c;
        ox8 ox8Var = this.e;
        v8 v8Var = this.d;
        View view = this.c;
        if (i4 <= 0) {
            view.setVisibility(8);
            v8Var.setVisibility(8);
            ox8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = ul.M(24.0f) * (i4 - 1);
        view.setLayoutParams(layoutParams);
        if (i4 > 1) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (ql0Var.e) {
            v8Var.setVisibility(8);
            ox8Var.setVisibility(0);
            ((CheckBoxBase) ox8Var.b).f(-1, ql0Var.f, false);
            return;
        }
        ox8Var.setVisibility(8);
        v8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) v8Var.getLayoutParams();
        if (ql0Var.d == 0) {
            e = ul.M(18.0f);
        } else {
            ht9 ht9Var = this.E;
            if (ht9Var != null) {
                TextPaint paint = v8Var.getPaint();
                ArrayList arrayList = ((yo9) ht9Var).a.u3;
                int indexOf = arrayList.indexOf(ql0Var);
                if (indexOf >= 0 && (i2 = ql0Var.c) > 0 && ql0Var.d > 0) {
                    int i5 = indexOf;
                    while (i5 > 0) {
                        ql0 ql0Var3 = (ql0) arrayList.get(i5 - 1);
                        int i6 = ql0Var3.c;
                        if (i6 < i2 || (i6 == i2 && ql0Var3.d <= 0)) {
                            break;
                        }
                        i5--;
                    }
                    int i7 = indexOf + 1;
                    while (i7 < arrayList.size() && (i3 = (ql0Var2 = (ql0) arrayList.get(i7)).c) >= i2 && (i3 != i2 || ql0Var2.d > 0)) {
                        i7++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(ul.o());
                    float f = 0.0f;
                    while (i5 < i7) {
                        ql0 ql0Var4 = (ql0) arrayList.get(i5);
                        if (ql0Var4.c == i2 && ql0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(ql0Var4.d + "."));
                        }
                        i5++;
                    }
                    e = ez6.e(10.0f, (int) Math.ceil(f), ul.M(28.0f));
                } else {
                    e = ez6.e(10.0f, (int) Math.ceil(paint.measureText(to9.l(new StringBuilder(), ql0Var.d, "."))), ul.M(28.0f));
                }
            } else {
                int M = ul.M(28.0f);
                TextPaint paint3 = v8Var.getPaint();
                e = ez6.e(10.0f, (int) Math.ceil(paint3.measureText(ql0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            v8Var.setLayoutParams(layoutParams2);
        }
        if (ql0Var.d == 0) {
            l = "";
        } else {
            l = to9.l(new StringBuilder(), ql0Var.d, ".");
        }
        v8Var.setText(l);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Di));
    }

    public final void d(defpackage.ql0 r27, defpackage.ht9 r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt9.d(ql0, ht9, boolean):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt9.dispatchDraw(android.graphics.Canvas):void");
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
                        ht9 ht9Var = this.E;
                        if (ht9Var != null) {
                            op9 op9Var = ((yo9) ht9Var).a;
                            co9 co9Var = op9Var.S3;
                            if (co9Var != null) {
                                co9Var.g();
                            }
                            op9Var.q3.onContentChanged();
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
        ff4 ff4Var;
        int M;
        boolean z;
        if (i()) {
            en9 en9Var = this.h;
            if (en9Var.getVisibility() == 0 && (layout = en9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.M == null) {
                    this.M = new ff4(this);
                }
                boolean z2 = true;
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + en9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + en9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + en9Var.getPaddingTop() + measuredHeight;
                int M2 = ul.M(3.333f);
                this.M.getClass();
                float x = ez6.x(16.0f, i, M2) - ((ul.M(23.66f) + ff4Var.a) + (ul.M(3.333f) << 1));
                this.M.getClass();
                int i3 = i2 - M2;
                float M3 = i3 - ul.M(17.66f);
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
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + ul.M(4.0f)) + M) + M2) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        ql0 ql0Var = this.y;
        if (ql0Var != null) {
            g(ql0Var.b);
        }
        en9 en9Var = this.h;
        if (en9Var.getVisibility() != 0) {
            en9Var.setVisibility(0);
            requestLayout();
        }
        en9Var.P();
        en9Var.setSelection(en9Var.length());
    }

    public en9 getAuthorEditText() {
        return this.h;
    }

    public en9 getEditText() {
        return this.f;
    }

    public ql0 getRow() {
        return this.y;
    }

    public op4 getStyleDelegate() {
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
    public final void j(ArrayList arrayList) {
        Layout layout;
        en9 en9Var = this.f;
        Layout layout2 = en9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new ls9(layout2, en9Var.getPaddingLeft() + en9Var.getLeft() + linearLayout.getLeft(), en9Var.getPaddingTop() + en9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        en9 en9Var2 = this.h;
        if (en9Var2.getVisibility() == 0 && (layout = en9Var2.getLayout()) != null) {
            arrayList.add(new ls9(layout, en9Var2.getPaddingLeft() + en9Var2.getLeft(), en9Var2.getPaddingTop() + en9Var2.getTop(), (byte) 2));
        }
    }

    public final boolean l() {
        if (this.h.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        ql0 ql0Var = this.y;
        if (ql0Var != null && (ql0Var.b instanceof TL_iv.pageBlockBlockquote)) {
            return true;
        }
        return false;
    }

    public final void o(boolean z) {
        ht9 ht9Var;
        this.f.setHint(getHint());
        if (!z && (ht9Var = this.E) != null) {
            ((yo9) ht9Var).a.q3.b(this, null);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        en9 en9Var = this.h;
        if (en9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        en9Var.layout(paddingLeft, measuredHeight, en9Var.getMeasuredWidth() + paddingLeft, en9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        en9 en9Var = this.h;
        if (en9Var.getVisibility() == 8) {
            this.P = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        en9Var.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
        int measuredHeight = linearLayout.getMeasuredHeight() + getPaddingTop();
        int paddingBottom = getPaddingBottom() + en9Var.getMeasuredHeight() + measuredHeight;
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
            if (getBackground() instanceof vn9) {
                ((vn9) getBackground()).a(svb.w0(svb.d6, this.a));
                invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void v() {
        ql0 ql0Var = this.y;
        if (ql0Var != null && n(ql0Var.b)) {
            TL_iv.PageBlock pageBlock = this.y.b;
            TL_iv.RichText f = mt9.f(this.h.getText());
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
            ff4 ff4Var = this.M;
            if (ff4Var != null) {
                if (drawable != ((zn) ff4Var.e) && drawable != ((q89) ff4Var.f)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void w() {
        ql0 ql0Var = this.y;
        if (ql0Var != null) {
            b(ql0Var.b, this.f.getText());
        }
    }
}
