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
public final class aq9 extends FrameLayout implements qrb, xpb {
    public xp9 E;
    public boolean F;
    public boolean G;
    public uk9 H;
    public String I;
    public int J;
    public qe9 K;
    public Drawable L;
    public bd4 M;
    public final RectF N;
    public boolean O;
    public int P;
    public zk Q;
    public int R;
    public int S;
    public boolean T;
    public Drawable U;
    public int V;
    public boolean W;
    public final trb a;
    public final Paint a0;
    public final LinearLayout b;
    public final View c;
    public final t8 d;
    public final eu8 e;
    public final tj9 f;
    public final tj9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public mk0 y;

    public aq9(Context context, trb trbVar) {
        super(context);
        this.r = new ArrayList();
        this.N = new RectF();
        this.R = -1;
        this.S = -1;
        this.a0 = new Paint(1);
        this.a = trbVar;
        setPadding(hl.M(16.0f), hl.M(5.0f), hl.M(16.0f), hl.M(4.66f));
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
        t8Var.setPaddingRelative(hl.M(6.0f), 0, 0, 0);
        t8Var.setSingleLine(true);
        t8Var.setIncludeFontPadding(false);
        t8Var.setTextSize(1, 16.0f);
        linearLayout.addView(t8Var, rwe.o(18, -2));
        eu8 eu8Var = new eu8(context, trbVar);
        this.e = eu8Var;
        eu8Var.setVisibility(8);
        eu8Var.setOnClickListener(new sp9(this, (byte) 0));
        linearLayout.addView(eu8Var, rwe.o(18, -2));
        tj9 tj9Var = new tj9(context, trbVar);
        this.f = tj9Var;
        tj9Var.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        tj9Var.setListener(new vp9(this));
        tj9Var.setDelegate(new ju3(this) {
            public final aq9 b;

            {
                this.b = this;
            }

            @Override
            public final void n() {
                byte b = r2;
                aq9 aq9Var = this.b;
                switch (b) {
                    case 0:
                        if (!aq9Var.T && aq9Var.y != null) {
                            aq9Var.K();
                            aq9.b(aq9Var.y.b, aq9Var.f.getText());
                            xp9 xp9Var = aq9Var.E;
                            if (xp9Var != null) {
                                ((ol9) xp9Var).a.Z3();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (aq9Var.y != null) {
                            aq9Var.v();
                            xp9 xp9Var2 = aq9Var.E;
                            if (xp9Var2 != null) {
                                ((ol9) xp9Var2).a.Z3();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        tj9Var.setOnFocusChangeListener(new ts0(this, (byte) 17));
        linearLayout.addView(tj9Var, rwe.l(1.0f, 0, -2));
        addView(linearLayout, rwe.e(-1, -2, 51));
        tj9 tj9Var2 = new tj9(context, trbVar);
        this.h = tj9Var2;
        tj9Var2.setPadding(hl.M(2.0f), hl.M(2.0f), hl.M(2.0f), hl.M(1.0f));
        tj9Var2.setAllowNewlines(false);
        tj9Var2.setInputType(147457);
        tj9Var2.setListener(new wp9(this));
        tj9Var2.setDelegate(new ju3(this) {
            public final aq9 b;

            {
                this.b = this;
            }

            @Override
            public final void n() {
                byte b = r2;
                aq9 aq9Var = this.b;
                switch (b) {
                    case 0:
                        if (!aq9Var.T && aq9Var.y != null) {
                            aq9Var.K();
                            aq9.b(aq9Var.y.b, aq9Var.f.getText());
                            xp9 xp9Var = aq9Var.E;
                            if (xp9Var != null) {
                                ((ol9) xp9Var).a.Z3();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (aq9Var.y != null) {
                            aq9Var.v();
                            xp9 xp9Var2 = aq9Var.E;
                            if (xp9Var2 != null) {
                                ((ol9) xp9Var2).a.Z3();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        tj9Var2.setVisibility(8);
        addView(tj9Var2, rwe.e(-1, -2, 51));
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
        pageBlock.text = cq9.f(charSequence);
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
                return xd6.M0(i, null);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return xd6.M0(2131754014, null);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                    return xd6.M0(2131754013, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                    return xd6.M0(2131754012, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                    return xd6.M0(2131754011, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                    return xd6.M0(2131754010, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    return xd6.M0(2131754004, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    return xd6.M0(2131754001, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    return xd6.M0(2131754001, null);
                }
                if (mk0Var.q) {
                    return xd6.M0(2131754000, null);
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

    public static boolean j(tj9 tj9Var, int i, int i2, int i3, int i4) {
        if (tj9Var.length() != 0 || i3 < i || i3 > tj9Var.getWidth() + i || i4 < i2 || i4 > tj9Var.getHeight() + i2) {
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

    public static zp9 q(mk0 mk0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str != null && mk0Var != null) {
            String trim = str.trim();
            int i3 = 2;
            if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
                return new zp9(new TL_iv.pageBlockDivider(), 0, 0);
            }
            String lowerCase = trim.toLowerCase();
            if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
                return new zp9(u(charAt - '0'), mk0Var.c, mk0Var.d);
            }
            if (!lowerCase.equals("/code") && !lowerCase.equals("/pre") && !lowerCase.equals("/preformatted")) {
                if (lowerCase.equals("/footer")) {
                    return new zp9(new TL_iv.pageBlockFooter(), 0, 0);
                }
                if (!lowerCase.equals("/quote") && !lowerCase.equals("/blockquote")) {
                    if (lowerCase.equals("/pullquote")) {
                        TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                        pageblockpullquote.caption = new TL_iv.textEmpty();
                        return new zp9(pageblockpullquote, 0, 0);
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
                                return new zp9(t(i3, i), 0, 0);
                            }
                        }
                        i = 2;
                        return new zp9(t(i3, i), 0, 0);
                    } else {
                        return null;
                    }
                }
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new zp9(pageblockblockquote, 0, 0);
            }
            return new zp9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static zp9 r(mk0 mk0Var, String str) {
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
                        return new zp9(u(i2), mk0Var.c, mk0Var.d);
                    }
                    return null;
                } else if (z2) {
                    if (mk0Var.c == 0 && length == 2) {
                        char charAt2 = str.charAt(0);
                        if (charAt2 != '-' && charAt2 != '*' && charAt2 != '+') {
                            if (charAt2 == '|') {
                                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                                pageblockblockquote.caption = new TL_iv.textEmpty();
                                return new zp9(pageblockblockquote, 0, 0);
                            }
                        } else {
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            c(pageblockparagraph, "");
                            return new zp9(pageblockparagraph, 1, 0);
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
                        return new zp9(pageblockparagraph2, 1, 1);
                    } else if (mk0Var.c == 0 && length == 4) {
                        char charAt4 = str.charAt(0);
                        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
                            return new zp9(new TL_iv.pageBlockDivider(), 0, 0);
                        }
                        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
                            return new zp9(new TL_iv.pageBlockPreformatted(), 0, 0);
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

    public static zp9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new zp9(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(xmb.f());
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

    public static boolean x(tj9 tj9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = tj9Var.getLayout();
        if (layout != null && tj9Var.length() != 0) {
            int paddingLeft = i3 - (tj9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (tj9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = hl.M(24.0f);
                int max = Math.max(0, (tj9Var.getWidth() - tj9Var.getPaddingLeft()) - tj9Var.getPaddingRight());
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
        return cq9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return cq9.r(pageBlock.text, pageBlock, true);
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
                uk9 uk9Var = new uk9(this, (byte) 1);
                this.H = uk9Var;
                postDelayed(uk9Var, 100L);
                return;
            }
        }
        this.J++;
        Editable text = this.f.getText();
        if (text != null) {
            for (pk2 pk2Var : (pk2[]) text.getSpans(0, text.length(), pk2.class)) {
                text.removeSpan(pk2Var);
            }
        }
        this.I = null;
    }

    public final void C(bj9 bj9Var) {
        if (this.E != null && this.y != null && bj9Var != null) {
            List<String> list = bj9Var.c;
            if (!list.isEmpty()) {
                for (String str : list) {
                    int p = p(str);
                    if (p != 0) {
                        ((ol9) this.E).c(this.y, p);
                        return;
                    }
                    zp9 q = q(this.y, str);
                    if (q == null) {
                        q = r(this.y, se4.p(str, " "));
                        continue;
                    }
                    if (q != null) {
                        ((ol9) this.E).d(this.y, q.a, q.b, q.c, q.d, q.e);
                        return;
                    }
                }
            }
        }
    }

    public final void D(Editable editable) {
        hm[] hmVarArr;
        mk0 mk0Var = this.y;
        if (mk0Var != null && em9.B3(mk0Var.b) && tn8.A(editable)) {
            tj9 tj9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = tj9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((tj9Var.getTextSize() * 0.85f) / 1.2f));
            for (yv3 yv3Var : (yv3[]) editable.getSpans(0, editable.length(), yv3.class)) {
                yv3Var.b = 0.85f;
            }
            for (hm hmVar : (hm[]) editable.getSpans(0, editable.length(), hm.class)) {
                hmVar.replaceFontMetrics(fontMetricsInt);
                hmVar.setSize(max);
            }
        }
    }

    public final void F() {
        xp9 xp9Var;
        int i;
        int i2;
        mk0 mk0Var = this.y;
        if (mk0Var != null && mk0Var.c > 0 && (xp9Var = this.E) != null) {
            int b = ((ol9) xp9Var).b(mk0Var);
            int a = ((ol9) this.E).a(this.y);
            mk0 mk0Var2 = this.y;
            if (mk0Var2.n) {
                if (mk0Var2.l <= 0) {
                    b = 0;
                } else {
                    b = hl.M(((i2 - 1) << 4) + 10);
                }
            }
            mk0 mk0Var3 = this.y;
            if (mk0Var3.o) {
                if (mk0Var3.m <= 0) {
                    a = 0;
                } else {
                    a = hl.M(((i - 1) << 4) + 10);
                }
            }
            if (b != getPaddingTop() || a != getPaddingBottom()) {
                setPadding(getPaddingLeft(), b, getPaddingRight(), a);
            }
        }
    }

    public final void G() {
        mk0 mk0Var = this.y;
        tj9 tj9Var = this.f;
        tj9 tj9Var2 = this.h;
        if (mk0Var != null && n(mk0Var.b) && (tj9Var.length() > 0 || tj9Var2.length() > 0)) {
            if (tj9Var2.getVisibility() != 0) {
                tj9Var2.setVisibility(0);
                requestLayout();
            }
        } else if (tj9Var2.getVisibility() != 8) {
            if (tj9Var2.isFocused()) {
                tj9Var.requestFocus();
            }
            tj9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        tj9 tj9Var = this.f;
        if (tj9Var.getText() != null) {
            Editable text = tj9Var.getText();
            int i2 = -1;
            if (m() && ((TL_iv.pageBlockBlockquote) this.y.b).collapsed && (layout = tj9Var.getLayout()) != null && layout.getLineCount() > 3 && (lineStart = layout.getLineStart(3)) < (i = text.length())) {
                i2 = lineStart;
            } else {
                i = -1;
            }
            if (i2 == this.R && i == this.S) {
                return;
            }
            this.T = true;
            try {
                zk zkVar = this.Q;
                if (zkVar != null) {
                    text.removeSpan(zkVar);
                }
                if (i2 >= 0) {
                    zk zkVar2 = this.Q;
                    if (zkVar2 == null) {
                        zkVar2 = new zk(this, (byte) 2);
                        this.Q = zkVar2;
                    }
                    text.setSpan(zkVar2, i2, i, 33);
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
        tj9 tj9Var = this.h;
        if (tj9Var != null) {
            tj9Var.updateColors();
        }
        int i = xrb.G6;
        trb trbVar = this.a;
        this.d.setTextColor(xrb.v0(i, trbVar));
        if (this.L != null) {
            int v0 = xrb.v0(xrb.Fi, trbVar);
            Drawable drawable = this.L;
            if (drawable != this.U || v0 != this.V) {
                this.U = drawable;
                this.V = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
        }
        qe9 qe9Var = this.K;
        if (qe9Var != null) {
            j2f.a(qe9Var, trbVar);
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
            hl.C2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = xrb.i6;
            vsb.R(linearLayout3, xrb.Y(xrb.v0(i, this.a), hl.M(3.0f), hl.M(3.0f)), null, vsb.M(i), this.a);
            this.s.setPadding(hl.M(6.0f), hl.M(2.0f), hl.M(2.0f), hl.M(2.0f));
            addView(this.s, rwe.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, rwe.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(2131230876);
            this.s.addView(this.x, rwe.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            jq8 jq8Var = wk2.a;
            synchronized (jq8Var.a) {
                if (!jq8Var.f) {
                    jq8Var.b.execute(new eq8(jq8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new sp9(this, (byte) 1));
            this.s.setOnLongClickListener(new Object());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = xrb.G6;
        int v0 = xrb.v0(i2, this.a);
        float f2 = 0.75f;
        if (TextUtils.isEmpty(str)) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        xrb.p1(f, v0);
        if (TextUtils.isEmpty(str)) {
            f2 = 0.5f;
        }
        rsb K = vsb.K(f2, i2);
        ImageView imageView2 = this.x;
        trb trbVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f3 = K.d;
        int P = vsb.P(i3, -1, 2, f3, trbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        vsb.N(imageView2, 5, i3, -1, 2, f3, trbVar, P, porterDuffColorFilter).h = mode;
        vsb.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(xd6.M0(2131754002, null));
        } else {
            textView2.setText(x67.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        Typeface typeface;
        mk0 mk0Var = this.y;
        boolean z = false;
        if (mk0Var != null && mk0Var.d > 0) {
            tj9 tj9Var = this.f;
            if (tj9Var.length() > 0 && (tj9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        if (z) {
            typeface = hl.o();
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
        String k;
        int i4 = mk0Var.c;
        eu8 eu8Var = this.e;
        t8 t8Var = this.d;
        View view = this.c;
        if (i4 <= 0) {
            view.setVisibility(8);
            t8Var.setVisibility(8);
            eu8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = hl.M(24.0f) * (i4 - 1);
        view.setLayoutParams(layoutParams);
        if (i4 > 1) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (mk0Var.e) {
            t8Var.setVisibility(8);
            eu8Var.setVisibility(0);
            ((CheckBoxBase) eu8Var.b).f(-1, mk0Var.f, false);
            return;
        }
        eu8Var.setVisibility(8);
        t8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) t8Var.getLayoutParams();
        if (mk0Var.d == 0) {
            e = hl.M(18.0f);
        } else {
            xp9 xp9Var = this.E;
            if (xp9Var != null) {
                TextPaint paint = t8Var.getPaint();
                ArrayList arrayList = ((ol9) xp9Var).a.t3;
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
                    paint2.setTypeface(hl.o());
                    float f = 0.0f;
                    while (i5 < i7) {
                        mk0 mk0Var4 = (mk0) arrayList.get(i5);
                        if (mk0Var4.c == i2 && mk0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(mk0Var4.d + "."));
                        }
                        i5++;
                    }
                    e = uv6.e(10.0f, (int) Math.ceil(f), hl.M(28.0f));
                } else {
                    e = uv6.e(10.0f, (int) Math.ceil(paint.measureText(jl9.k(new StringBuilder(), mk0Var.d, "."))), hl.M(28.0f));
                }
            } else {
                int M = hl.M(28.0f);
                TextPaint paint3 = t8Var.getPaint();
                e = uv6.e(10.0f, (int) Math.ceil(paint3.measureText(mk0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            t8Var.setLayoutParams(layoutParams2);
        }
        if (mk0Var.d == 0) {
            k = "";
        } else {
            k = jl9.k(new StringBuilder(), mk0Var.d, ".");
        }
        t8Var.setText(k);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Fi));
    }

    public final void d(defpackage.mk0 r27, defpackage.xp9 r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq9.d(mk0, xp9, boolean):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq9.dispatchDraw(android.graphics.Canvas):void");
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
                        xp9 xp9Var = this.E;
                        if (xp9Var != null) {
                            em9 em9Var = ((ol9) xp9Var).a;
                            rk9 rk9Var = em9Var.R3;
                            if (rk9Var != null) {
                                rk9Var.g();
                            }
                            em9Var.p3.onContentChanged();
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
        bd4 bd4Var;
        int M;
        boolean z;
        if (i()) {
            tj9 tj9Var = this.h;
            if (tj9Var.getVisibility() == 0 && (layout = tj9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.M == null) {
                    this.M = new bd4(this);
                }
                boolean z2 = true;
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + tj9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + tj9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + tj9Var.getPaddingTop() + measuredHeight;
                int M2 = hl.M(3.333f);
                this.M.getClass();
                float y = uv6.y(16.0f, i, M2) - ((hl.M(23.66f) + bd4Var.a) + (hl.M(3.333f) << 1));
                this.M.getClass();
                int i3 = i2 - M2;
                float M3 = i3 - hl.M(17.66f);
                float f = i3;
                if (lineRight > y) {
                    z = true;
                } else {
                    z = false;
                }
                if (lineBottom <= M3 || lineTop >= f) {
                    z2 = false;
                }
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + hl.M(4.0f)) + M) + M2) - i2));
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
        tj9 tj9Var = this.h;
        if (tj9Var.getVisibility() != 0) {
            tj9Var.setVisibility(0);
            requestLayout();
        }
        tj9Var.O();
        tj9Var.setSelection(tj9Var.length());
    }

    public tj9 getAuthorEditText() {
        return this.h;
    }

    public tj9 getEditText() {
        return this.f;
    }

    public mk0 getRow() {
        return this.y;
    }

    public mn4 getStyleDelegate() {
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
        tj9 tj9Var = this.f;
        Layout layout2 = tj9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new bp9(layout2, tj9Var.getPaddingLeft() + tj9Var.getLeft() + linearLayout.getLeft(), tj9Var.getPaddingTop() + tj9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        tj9 tj9Var2 = this.h;
        if (tj9Var2.getVisibility() == 0 && (layout = tj9Var2.getLayout()) != null) {
            arrayList.add(new bp9(layout, tj9Var2.getPaddingLeft() + tj9Var2.getLeft(), tj9Var2.getPaddingTop() + tj9Var2.getTop(), (byte) 2));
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
        xp9 xp9Var;
        this.f.setHint(getHint());
        if (!z && (xp9Var = this.E) != null) {
            ((ol9) xp9Var).a.p3.b(this, null);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        tj9 tj9Var = this.h;
        if (tj9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        tj9Var.layout(paddingLeft, measuredHeight, tj9Var.getMeasuredWidth() + paddingLeft, tj9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        tj9 tj9Var = this.h;
        if (tj9Var.getVisibility() == 8) {
            this.P = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        tj9Var.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
        int measuredHeight = linearLayout.getMeasuredHeight() + getPaddingTop();
        int paddingBottom = getPaddingBottom() + tj9Var.getMeasuredHeight() + measuredHeight;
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
            if (getBackground() instanceof kk9) {
                ((kk9) getBackground()).a(xrb.v0(xrb.d6, this.a));
                invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void v() {
        mk0 mk0Var = this.y;
        if (mk0Var != null && n(mk0Var.b)) {
            TL_iv.PageBlock pageBlock = this.y.b;
            TL_iv.RichText f = cq9.f(this.h.getText());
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
            bd4 bd4Var = this.M;
            if (bd4Var != null) {
                if (drawable != ((hn) bd4Var.e) && drawable != ((c59) bd4Var.f)) {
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
