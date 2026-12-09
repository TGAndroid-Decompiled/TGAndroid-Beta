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
public final class fu9 extends FrameLayout implements fwb, oub {
    public cu9 E;
    public boolean F;
    public boolean G;
    public zo9 H;
    public String I;
    public int J;
    public dj9 K;
    public Drawable L;
    public jf4 M;
    public final RectF N;
    public boolean O;
    public int P;
    public tl Q;
    public int R;
    public int S;
    public boolean T;
    public Drawable U;
    public int V;
    public boolean W;
    public final iwb a;
    public final Paint a0;
    public final LinearLayout b;
    public final View c;
    public final v8 d;
    public final uy8 e;
    public final yn9 f;
    public final yn9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public vl0 y;

    public fu9(Context context, iwb iwbVar) {
        super(context);
        this.r = new ArrayList();
        this.N = new RectF();
        this.R = -1;
        this.S = -1;
        this.a0 = new Paint(1);
        this.a = iwbVar;
        setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(16.0f), bm.M(4.66f));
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
        v8Var.setPaddingRelative(bm.M(6.0f), 0, 0, 0);
        v8Var.setSingleLine(true);
        v8Var.setIncludeFontPadding(false);
        v8Var.setTextSize(1, 16.0f);
        linearLayout.addView(v8Var, k1f.o(18, -2));
        uy8 uy8Var = new uy8(context, iwbVar);
        this.e = uy8Var;
        uy8Var.setVisibility(8);
        uy8Var.setOnClickListener(new wt9(this, (byte) 0));
        linearLayout.addView(uy8Var, k1f.o(18, -2));
        yn9 yn9Var = new yn9(context, iwbVar);
        this.f = yn9Var;
        yn9Var.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        yn9Var.setListener(new au9(this));
        yn9Var.setDelegate(new hw3(this) {
            public final fu9 b;

            {
                this.b = this;
            }

            @Override
            public final void o() {
                byte b = r2;
                fu9 fu9Var = this.b;
                switch (b) {
                    case 0:
                        if (!fu9Var.T && fu9Var.y != null) {
                            fu9Var.K();
                            fu9.b(fu9Var.y.b, fu9Var.f.getText());
                            cu9 cu9Var = fu9Var.E;
                            if (cu9Var != null) {
                                ((tp9) cu9Var).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (fu9Var.y != null) {
                            fu9Var.v();
                            cu9 cu9Var2 = fu9Var.E;
                            if (cu9Var2 != null) {
                                ((tp9) cu9Var2).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        yn9Var.setOnFocusChangeListener(new cu0(this, (byte) 17));
        linearLayout.addView(yn9Var, k1f.l(1.0f, 0, -2));
        addView(linearLayout, k1f.e(-1, -2, 51));
        yn9 yn9Var2 = new yn9(context, iwbVar);
        this.h = yn9Var2;
        yn9Var2.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(1.0f));
        yn9Var2.setAllowNewlines(false);
        yn9Var2.setInputType(147457);
        yn9Var2.setListener(new bu9(this));
        yn9Var2.setDelegate(new hw3(this) {
            public final fu9 b;

            {
                this.b = this;
            }

            @Override
            public final void o() {
                byte b = r2;
                fu9 fu9Var = this.b;
                switch (b) {
                    case 0:
                        if (!fu9Var.T && fu9Var.y != null) {
                            fu9Var.K();
                            fu9.b(fu9Var.y.b, fu9Var.f.getText());
                            cu9 cu9Var = fu9Var.E;
                            if (cu9Var != null) {
                                ((tp9) cu9Var).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (fu9Var.y != null) {
                            fu9Var.v();
                            cu9 cu9Var2 = fu9Var.E;
                            if (cu9Var2 != null) {
                                ((tp9) cu9Var2).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        yn9Var2.setVisibility(8);
        addView(yn9Var2, k1f.e(-1, -2, 51));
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
        pageBlock.text = hu9.f(charSequence);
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
        vl0 vl0Var = this.y;
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                if (vl0Var.p) {
                    i = 2131753999;
                } else {
                    i = 2131754015;
                }
                return kh6.M0(i, null);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return kh6.M0(2131754014, null);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                    return kh6.M0(2131754013, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                    return kh6.M0(2131754012, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                    return kh6.M0(2131754011, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                    return kh6.M0(2131754010, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    return kh6.M0(2131754004, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    return kh6.M0(2131754001, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    return kh6.M0(2131754001, null);
                }
                if (vl0Var.q) {
                    return kh6.M0(2131754000, null);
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

    public static boolean k(yn9 yn9Var, int i, int i2, int i3, int i4) {
        if (yn9Var.length() != 0 || i3 < i || i3 > yn9Var.getWidth() + i || i4 < i2 || i4 > yn9Var.getHeight() + i2) {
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

    public static eu9 q(vl0 vl0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str != null && vl0Var != null) {
            String trim = str.trim();
            int i3 = 2;
            if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
                return new eu9(new TL_iv.pageBlockDivider(), 0, 0);
            }
            String lowerCase = trim.toLowerCase();
            if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
                return new eu9(u(charAt - '0'), vl0Var.c, vl0Var.d);
            }
            if (!lowerCase.equals("/code") && !lowerCase.equals("/pre") && !lowerCase.equals("/preformatted")) {
                if (lowerCase.equals("/footer")) {
                    return new eu9(new TL_iv.pageBlockFooter(), 0, 0);
                }
                if (!lowerCase.equals("/quote") && !lowerCase.equals("/blockquote")) {
                    if (lowerCase.equals("/pullquote")) {
                        TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                        pageblockpullquote.caption = new TL_iv.textEmpty();
                        return new eu9(pageblockpullquote, 0, 0);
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
                                return new eu9(t(i3, i), 0, 0);
                            }
                        }
                        i = 2;
                        return new eu9(t(i3, i), 0, 0);
                    } else {
                        return null;
                    }
                }
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new eu9(pageblockblockquote, 0, 0);
            }
            return new eu9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static eu9 r(vl0 vl0Var, String str) {
        int length;
        boolean z;
        char charAt;
        if (vl0Var != null && str != null && (length = str.length()) >= 2) {
            int i = length - 1;
            if (str.charAt(i) == ' ') {
                TL_iv.PageBlock pageBlock = vl0Var.b;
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
                        return new eu9(u(i2), vl0Var.c, vl0Var.d);
                    }
                    return null;
                } else if (z2) {
                    if (vl0Var.c == 0 && length == 2) {
                        char charAt2 = str.charAt(0);
                        if (charAt2 != '-' && charAt2 != '*' && charAt2 != '+') {
                            if (charAt2 == '|') {
                                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                                pageblockblockquote.caption = new TL_iv.textEmpty();
                                return new eu9(pageblockblockquote, 0, 0);
                            }
                        } else {
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            c(pageblockparagraph, "");
                            return new eu9(pageblockparagraph, 1, 0);
                        }
                    }
                    if (vl0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
                        return s(false);
                    }
                    if (vl0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
                        char charAt3 = str.charAt(1);
                        if (charAt3 == ' ') {
                            return s(false);
                        }
                        if (charAt3 == 'x' || charAt3 == 'X') {
                            return s(true);
                        }
                    }
                    if (vl0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
                        TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                        c(pageblockparagraph2, "");
                        return new eu9(pageblockparagraph2, 1, 1);
                    } else if (vl0Var.c == 0 && length == 4) {
                        char charAt4 = str.charAt(0);
                        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
                            return new eu9(new TL_iv.pageBlockDivider(), 0, 0);
                        }
                        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
                            return new eu9(new TL_iv.pageBlockPreformatted(), 0, 0);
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

    public static eu9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new eu9(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(orb.f());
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

    public static boolean x(yn9 yn9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = yn9Var.getLayout();
        if (layout != null && yn9Var.length() != 0) {
            int paddingLeft = i3 - (yn9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (yn9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = bm.M(24.0f);
                int max = Math.max(0, (yn9Var.getWidth() - yn9Var.getPaddingLeft()) - yn9Var.getPaddingRight());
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
        return hu9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return hu9.r(pageBlock.text, pageBlock, true);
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
        vl0 vl0Var = this.y;
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                zo9 zo9Var = new zo9(this, (byte) 1);
                this.H = zo9Var;
                postDelayed(zo9Var, 100L);
                return;
            }
        }
        this.J++;
        Editable text = this.f.getText();
        if (text != null) {
            for (em2 em2Var : (em2[]) text.getSpans(0, text.length(), em2.class)) {
                text.removeSpan(em2Var);
            }
        }
        this.I = null;
    }

    public final void C(gn9 gn9Var) {
        if (this.E != null && this.y != null && gn9Var != null) {
            List<String> list = gn9Var.c;
            if (!list.isEmpty()) {
                for (String str : list) {
                    int p = p(str);
                    if (p != 0) {
                        ((tp9) this.E).c(this.y, p);
                        return;
                    }
                    eu9 q = q(this.y, str);
                    if (q == null) {
                        q = r(this.y, bh4.o(str, " "));
                        continue;
                    }
                    if (q != null) {
                        ((tp9) this.E).d(this.y, q.a, q.b, q.c, q.d, q.e);
                        return;
                    }
                }
            }
        }
    }

    public final void D(Editable editable) {
        bn[] bnVarArr;
        vl0 vl0Var = this.y;
        if (vl0Var != null && jq9.F3(vl0Var.b) && js8.A(editable)) {
            yn9 yn9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = yn9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((yn9Var.getTextSize() * 0.85f) / 1.2f));
            for (ay3 ay3Var : (ay3[]) editable.getSpans(0, editable.length(), ay3.class)) {
                ay3Var.b = 0.85f;
            }
            for (bn bnVar : (bn[]) editable.getSpans(0, editable.length(), bn.class)) {
                bnVar.replaceFontMetrics(fontMetricsInt);
                bnVar.setSize(max);
            }
        }
    }

    public final void F() {
        cu9 cu9Var;
        int i;
        int i2;
        vl0 vl0Var = this.y;
        if (vl0Var != null && vl0Var.c > 0 && (cu9Var = this.E) != null) {
            int b = ((tp9) cu9Var).b(vl0Var);
            int a = ((tp9) this.E).a(this.y);
            vl0 vl0Var2 = this.y;
            if (vl0Var2.n) {
                if (vl0Var2.l <= 0) {
                    b = 0;
                } else {
                    b = bm.M(((i2 - 1) << 4) + 10);
                }
            }
            vl0 vl0Var3 = this.y;
            if (vl0Var3.o) {
                if (vl0Var3.m <= 0) {
                    a = 0;
                } else {
                    a = bm.M(((i - 1) << 4) + 10);
                }
            }
            if (b != getPaddingTop() || a != getPaddingBottom()) {
                setPadding(getPaddingLeft(), b, getPaddingRight(), a);
            }
        }
    }

    public final void G() {
        vl0 vl0Var = this.y;
        yn9 yn9Var = this.f;
        yn9 yn9Var2 = this.h;
        if (vl0Var != null && n(vl0Var.b) && (yn9Var.length() > 0 || yn9Var2.length() > 0)) {
            if (yn9Var2.getVisibility() != 0) {
                yn9Var2.setVisibility(0);
                requestLayout();
            }
        } else if (yn9Var2.getVisibility() != 8) {
            if (yn9Var2.isFocused()) {
                yn9Var.requestFocus();
            }
            yn9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        yn9 yn9Var = this.f;
        if (yn9Var.getText() != null) {
            Editable text = yn9Var.getText();
            int i2 = -1;
            if (m() && ((TL_iv.pageBlockBlockquote) this.y.b).collapsed && (layout = yn9Var.getLayout()) != null && layout.getLineCount() > 3 && (lineStart = layout.getLineStart(3)) < (i = text.length())) {
                i2 = lineStart;
            } else {
                i = -1;
            }
            if (i2 == this.R && i == this.S) {
                return;
            }
            this.T = true;
            try {
                tl tlVar = this.Q;
                if (tlVar != null) {
                    text.removeSpan(tlVar);
                }
                if (i2 >= 0) {
                    tl tlVar2 = this.Q;
                    if (tlVar2 == null) {
                        tlVar2 = new tl(this, (byte) 2);
                        this.Q = tlVar2;
                    }
                    text.setSpan(tlVar2, i2, i, 33);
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
        yn9 yn9Var = this.h;
        if (yn9Var != null) {
            yn9Var.updateColors();
        }
        int i = nwb.G6;
        iwb iwbVar = this.a;
        this.d.setTextColor(nwb.w0(i, iwbVar));
        if (this.L != null) {
            int w0 = nwb.w0(nwb.Di, iwbVar);
            Drawable drawable = this.L;
            if (drawable != this.U || w0 != this.V) {
                this.U = drawable;
                this.V = w0;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
        }
        dj9 dj9Var = this.K;
        if (dj9Var != null) {
            g7f.a(dj9Var, iwbVar);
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
            bm.E2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = nwb.i6;
            lxb.R(linearLayout3, nwb.Y(nwb.w0(i, this.a), bm.M(3.0f), bm.M(3.0f)), null, lxb.M(i), this.a);
            this.s.setPadding(bm.M(6.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
            addView(this.s, k1f.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, k1f.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(2131230876);
            this.s.addView(this.x, k1f.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            zu8 zu8Var = lm2.a;
            synchronized (zu8Var.a) {
                if (!zu8Var.f) {
                    zu8Var.b.execute(new uu8(zu8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new wt9(this, (byte) 1));
            this.s.setOnLongClickListener(new Object());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = nwb.G6;
        int w0 = nwb.w0(i2, this.a);
        float f2 = 0.75f;
        if (TextUtils.isEmpty(str)) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        nwb.r1(f, w0);
        if (TextUtils.isEmpty(str)) {
            f2 = 0.5f;
        }
        hxb K = lxb.K(f2, i2);
        ImageView imageView2 = this.x;
        iwb iwbVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f3 = K.d;
        int P = lxb.P(i3, -1, 2, f3, iwbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        lxb.N(imageView2, 5, i3, -1, 2, f3, iwbVar, P, porterDuffColorFilter).h = mode;
        lxb.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(kh6.M0(2131754002, null));
        } else {
            textView2.setText(ma7.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        Typeface typeface;
        vl0 vl0Var = this.y;
        boolean z = false;
        if (vl0Var != null && vl0Var.d > 0) {
            yn9 yn9Var = this.f;
            if (yn9Var.length() > 0 && (yn9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        if (z) {
            typeface = bm.o();
        } else {
            typeface = null;
        }
        this.d.setTypeface(typeface);
        vl0 vl0Var2 = this.y;
        if (vl0Var2 != null && vl0Var2.d > 0) {
            a(vl0Var2);
        }
    }

    public final void a(vl0 vl0Var) {
        int i;
        int e;
        int i2;
        vl0 vl0Var2;
        int i3;
        String l;
        int i4 = vl0Var.c;
        uy8 uy8Var = this.e;
        v8 v8Var = this.d;
        View view = this.c;
        if (i4 <= 0) {
            view.setVisibility(8);
            v8Var.setVisibility(8);
            uy8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = bm.M(24.0f) * (i4 - 1);
        view.setLayoutParams(layoutParams);
        if (i4 > 1) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (vl0Var.e) {
            v8Var.setVisibility(8);
            uy8Var.setVisibility(0);
            ((CheckBoxBase) uy8Var.b).f(-1, vl0Var.f, false);
            return;
        }
        uy8Var.setVisibility(8);
        v8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) v8Var.getLayoutParams();
        if (vl0Var.d == 0) {
            e = bm.M(18.0f);
        } else {
            cu9 cu9Var = this.E;
            if (cu9Var != null) {
                TextPaint paint = v8Var.getPaint();
                ArrayList arrayList = ((tp9) cu9Var).a.u3;
                int indexOf = arrayList.indexOf(vl0Var);
                if (indexOf >= 0 && (i2 = vl0Var.c) > 0 && vl0Var.d > 0) {
                    int i5 = indexOf;
                    while (i5 > 0) {
                        vl0 vl0Var3 = (vl0) arrayList.get(i5 - 1);
                        int i6 = vl0Var3.c;
                        if (i6 < i2 || (i6 == i2 && vl0Var3.d <= 0)) {
                            break;
                        }
                        i5--;
                    }
                    int i7 = indexOf + 1;
                    while (i7 < arrayList.size() && (i3 = (vl0Var2 = (vl0) arrayList.get(i7)).c) >= i2 && (i3 != i2 || vl0Var2.d > 0)) {
                        i7++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(bm.o());
                    float f = 0.0f;
                    while (i5 < i7) {
                        vl0 vl0Var4 = (vl0) arrayList.get(i5);
                        if (vl0Var4.c == i2 && vl0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(vl0Var4.d + "."));
                        }
                        i5++;
                    }
                    e = j07.e(10.0f, (int) Math.ceil(f), bm.M(28.0f));
                } else {
                    e = j07.e(10.0f, (int) Math.ceil(paint.measureText(op9.l(new StringBuilder(), vl0Var.d, "."))), bm.M(28.0f));
                }
            } else {
                int M = bm.M(28.0f);
                TextPaint paint3 = v8Var.getPaint();
                e = j07.e(10.0f, (int) Math.ceil(paint3.measureText(vl0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            v8Var.setLayoutParams(layoutParams2);
        }
        if (vl0Var.d == 0) {
            l = "";
        } else {
            l = op9.l(new StringBuilder(), vl0Var.d, ".");
        }
        v8Var.setText(l);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Di));
    }

    public final void d(defpackage.vl0 r27, defpackage.cu9 r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu9.d(vl0, cu9, boolean):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu9.dispatchDraw(android.graphics.Canvas):void");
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
                        cu9 cu9Var = this.E;
                        if (cu9Var != null) {
                            jq9 jq9Var = ((tp9) cu9Var).a;
                            wo9 wo9Var = jq9Var.S3;
                            if (wo9Var != null) {
                                wo9Var.g();
                            }
                            jq9Var.q3.onContentChanged();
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
        jf4 jf4Var;
        int M;
        boolean z;
        if (i()) {
            yn9 yn9Var = this.h;
            if (yn9Var.getVisibility() == 0 && (layout = yn9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.M == null) {
                    this.M = new jf4(this);
                }
                boolean z2 = true;
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + yn9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + yn9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + yn9Var.getPaddingTop() + measuredHeight;
                int M2 = bm.M(3.333f);
                this.M.getClass();
                float x = j07.x(16.0f, i, M2) - ((bm.M(23.66f) + jf4Var.a) + (bm.M(3.333f) << 1));
                this.M.getClass();
                int i3 = i2 - M2;
                float M3 = i3 - bm.M(17.66f);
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
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + bm.M(4.0f)) + M) + M2) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        vl0 vl0Var = this.y;
        if (vl0Var != null) {
            g(vl0Var.b);
        }
        yn9 yn9Var = this.h;
        if (yn9Var.getVisibility() != 0) {
            yn9Var.setVisibility(0);
            requestLayout();
        }
        yn9Var.P();
        yn9Var.setSelection(yn9Var.length());
    }

    public yn9 getAuthorEditText() {
        return this.h;
    }

    public yn9 getEditText() {
        return this.f;
    }

    public vl0 getRow() {
        return this.y;
    }

    public up4 getStyleDelegate() {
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
        yn9 yn9Var = this.f;
        Layout layout2 = yn9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new gt9(layout2, yn9Var.getPaddingLeft() + yn9Var.getLeft() + linearLayout.getLeft(), yn9Var.getPaddingTop() + yn9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        yn9 yn9Var2 = this.h;
        if (yn9Var2.getVisibility() == 0 && (layout = yn9Var2.getLayout()) != null) {
            arrayList.add(new gt9(layout, yn9Var2.getPaddingLeft() + yn9Var2.getLeft(), yn9Var2.getPaddingTop() + yn9Var2.getTop(), (byte) 2));
        }
    }

    public final boolean l() {
        if (this.h.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        vl0 vl0Var = this.y;
        if (vl0Var != null && (vl0Var.b instanceof TL_iv.pageBlockBlockquote)) {
            return true;
        }
        return false;
    }

    public final void o(boolean z) {
        cu9 cu9Var;
        this.f.setHint(getHint());
        if (!z && (cu9Var = this.E) != null) {
            ((tp9) cu9Var).a.q3.b(this, null);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        yn9 yn9Var = this.h;
        if (yn9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        yn9Var.layout(paddingLeft, measuredHeight, yn9Var.getMeasuredWidth() + paddingLeft, yn9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        yn9 yn9Var = this.h;
        if (yn9Var.getVisibility() == 8) {
            this.P = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        yn9Var.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
        int measuredHeight = linearLayout.getMeasuredHeight() + getPaddingTop();
        int paddingBottom = getPaddingBottom() + yn9Var.getMeasuredHeight() + measuredHeight;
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
            if (getBackground() instanceof po9) {
                ((po9) getBackground()).a(nwb.w0(nwb.d6, this.a));
                invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void v() {
        vl0 vl0Var = this.y;
        if (vl0Var != null && n(vl0Var.b)) {
            TL_iv.PageBlock pageBlock = this.y.b;
            TL_iv.RichText f = hu9.f(this.h.getText());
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
            jf4 jf4Var = this.M;
            if (jf4Var != null) {
                if (drawable != ((ho) jf4Var.e) && drawable != ((v99) jf4Var.f)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void w() {
        vl0 vl0Var = this.y;
        if (vl0Var != null) {
            b(vl0Var.b, this.f.getText());
        }
    }
}
