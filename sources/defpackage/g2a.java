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
public final class g2a extends FrameLayout implements c6c, j4c {
    public d2a H;
    public boolean I;
    public boolean J;
    public ax9 K;
    public String L;
    public int M;
    public ar9 N;
    public Drawable O;
    public mj4 P;
    public final RectF Q;
    public boolean R;
    public int S;
    public ul T;
    public int U;
    public int V;
    public boolean W;
    public final f6c a;
    public Drawable a0;
    public final LinearLayout b;
    public int b0;
    public final View c;
    public boolean c0;
    public final w8 d;
    public final Paint d0;
    public final l69 e;
    public final yv9 f;
    public final yv9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public mm0 y;

    public g2a(Context context, f6c f6cVar) {
        super(context);
        this.r = new ArrayList();
        this.Q = new RectF();
        this.U = -1;
        this.V = -1;
        this.d0 = new Paint(1);
        this.a = f6cVar;
        setPadding(cm.M(16.0f), cm.M(5.0f), cm.M(16.0f), cm.M(4.66f));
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
        w8Var.setPaddingRelative(cm.M(6.0f), 0, 0, 0);
        w8Var.setSingleLine(true);
        w8Var.setIncludeFontPadding(false);
        w8Var.setTextSize(1, 16.0f);
        linearLayout.addView(w8Var, zdf.o(18, -2));
        l69 l69Var = new l69(context, f6cVar);
        this.e = l69Var;
        l69Var.setVisibility(8);
        l69Var.setOnClickListener(new y1a(this, (byte) 0));
        linearLayout.addView(l69Var, zdf.o(18, -2));
        yv9 yv9Var = new yv9(context, f6cVar);
        this.f = yv9Var;
        yv9Var.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        yv9Var.setListener(new b2a(this));
        yv9Var.setDelegate(new jz3(this) {
            public final g2a b;

            {
                this.b = this;
            }

            @Override
            public final void i() {
                byte b = r2;
                g2a g2aVar = this.b;
                switch (b) {
                    case 0:
                        if (!g2aVar.W && g2aVar.y != null) {
                            g2aVar.K();
                            g2a.b(g2aVar.y.b, g2aVar.f.getText());
                            d2a d2aVar = g2aVar.H;
                            if (d2aVar != null) {
                                ((tx9) d2aVar).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (g2aVar.y != null) {
                            g2aVar.v();
                            d2a d2aVar2 = g2aVar.H;
                            if (d2aVar2 != null) {
                                ((tx9) d2aVar2).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        yv9Var.setOnFocusChangeListener(new qu0(this, (byte) 17));
        linearLayout.addView(yv9Var, zdf.l(1.0f, 0, -2));
        addView(linearLayout, zdf.e(-1, -2, 51));
        yv9 yv9Var2 = new yv9(context, f6cVar);
        this.h = yv9Var2;
        yv9Var2.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(1.0f));
        yv9Var2.setAllowNewlines(false);
        yv9Var2.setInputType(147457);
        yv9Var2.setListener(new c2a(this));
        yv9Var2.setDelegate(new jz3(this) {
            public final g2a b;

            {
                this.b = this;
            }

            @Override
            public final void i() {
                byte b = r2;
                g2a g2aVar = this.b;
                switch (b) {
                    case 0:
                        if (!g2aVar.W && g2aVar.y != null) {
                            g2aVar.K();
                            g2a.b(g2aVar.y.b, g2aVar.f.getText());
                            d2a d2aVar = g2aVar.H;
                            if (d2aVar != null) {
                                ((tx9) d2aVar).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (g2aVar.y != null) {
                            g2aVar.v();
                            d2a d2aVar2 = g2aVar.H;
                            if (d2aVar2 != null) {
                                ((tx9) d2aVar2).a.d4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        yv9Var2.setVisibility(8);
        addView(yv9Var2, zdf.e(-1, -2, 51));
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
        pageBlock.text = i2a.f(charSequence);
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
        mm0 mm0Var = this.y;
        if (mm0Var != null) {
            TL_iv.PageBlock pageBlock = mm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                if (mm0Var.p) {
                    i = 2131753999;
                } else {
                    i = 2131754015;
                }
                return on6.M0(i, null);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return on6.M0(2131754014, null);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                    return on6.M0(2131754013, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                    return on6.M0(2131754012, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                    return on6.M0(2131754011, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                    return on6.M0(2131754010, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    return on6.M0(2131754004, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    return on6.M0(2131754001, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    return on6.M0(2131754001, null);
                }
                if (mm0Var.q) {
                    return on6.M0(2131754000, null);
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

    public static boolean k(yv9 yv9Var, int i, int i2, int i3, int i4) {
        if (yv9Var.length() != 0 || i3 < i || i3 > yv9Var.getWidth() + i || i4 < i2 || i4 > yv9Var.getHeight() + i2) {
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

    public static f2a q(mm0 mm0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str != null && mm0Var != null) {
            String trim = str.trim();
            int i3 = 2;
            if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
                return new f2a(new TL_iv.pageBlockDivider(), 0, 0);
            }
            String lowerCase = trim.toLowerCase();
            if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
                return new f2a(u(charAt - '0'), mm0Var.c, mm0Var.d);
            }
            if (!lowerCase.equals("/code") && !lowerCase.equals("/pre") && !lowerCase.equals("/preformatted")) {
                if (lowerCase.equals("/footer")) {
                    return new f2a(new TL_iv.pageBlockFooter(), 0, 0);
                }
                if (!lowerCase.equals("/quote") && !lowerCase.equals("/blockquote")) {
                    if (lowerCase.equals("/pullquote")) {
                        TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                        pageblockpullquote.caption = new TL_iv.textEmpty();
                        return new f2a(pageblockpullquote, 0, 0);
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
                                return new f2a(t(i3, i), 0, 0);
                            }
                        }
                        i = 2;
                        return new f2a(t(i3, i), 0, 0);
                    } else {
                        return null;
                    }
                }
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new f2a(pageblockblockquote, 0, 0);
            }
            return new f2a(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static f2a r(mm0 mm0Var, String str) {
        int length;
        boolean z;
        char charAt;
        if (mm0Var != null && str != null && (length = str.length()) >= 2) {
            int i = length - 1;
            if (str.charAt(i) == ' ') {
                TL_iv.PageBlock pageBlock = mm0Var.b;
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
                        return new f2a(u(i2), mm0Var.c, mm0Var.d);
                    }
                    return null;
                } else if (z2) {
                    if (mm0Var.c == 0 && length == 2) {
                        char charAt2 = str.charAt(0);
                        if (charAt2 != '-' && charAt2 != '*' && charAt2 != '+') {
                            if (charAt2 == '|') {
                                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                                pageblockblockquote.caption = new TL_iv.textEmpty();
                                return new f2a(pageblockblockquote, 0, 0);
                            }
                        } else {
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            c(pageblockparagraph, "");
                            return new f2a(pageblockparagraph, 1, 0);
                        }
                    }
                    if (mm0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
                        return s(false);
                    }
                    if (mm0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
                        char charAt3 = str.charAt(1);
                        if (charAt3 == ' ') {
                            return s(false);
                        }
                        if (charAt3 == 'x' || charAt3 == 'X') {
                            return s(true);
                        }
                    }
                    if (mm0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
                        TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                        c(pageblockparagraph2, "");
                        return new f2a(pageblockparagraph2, 1, 1);
                    } else if (mm0Var.c == 0 && length == 4) {
                        char charAt4 = str.charAt(0);
                        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
                            return new f2a(new TL_iv.pageBlockDivider(), 0, 0);
                        }
                        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
                            return new f2a(new TL_iv.pageBlockPreformatted(), 0, 0);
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

    public static f2a s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new f2a(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(k1c.f());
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

    public static boolean x(yv9 yv9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = yv9Var.getLayout();
        if (layout != null && yv9Var.length() != 0) {
            int paddingLeft = i3 - (yv9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (yv9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = cm.M(24.0f);
                int max = Math.max(0, (yv9Var.getWidth() - yv9Var.getPaddingLeft()) - yv9Var.getPaddingRight());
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
        return i2a.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return i2a.r(pageBlock.text, pageBlock, true);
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
        mm0 mm0Var = this.y;
        if (mm0Var != null) {
            TL_iv.PageBlock pageBlock = mm0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                ax9 ax9Var = new ax9(this, (byte) 1);
                this.K = ax9Var;
                postDelayed(ax9Var, 100L);
                return;
            }
        }
        this.M++;
        Editable text = this.f.getText();
        if (text != null) {
            for (tn2 tn2Var : (tn2[]) text.getSpans(0, text.length(), tn2.class)) {
                text.removeSpan(tn2Var);
            }
        }
        this.L = null;
    }

    public final void C(fv9 fv9Var) {
        if (this.H != null && this.y != null && fv9Var != null) {
            List<String> list = fv9Var.c;
            if (!list.isEmpty()) {
                for (String str : list) {
                    int p = p(str);
                    if (p != 0) {
                        ((tx9) this.H).c(this.y, p);
                        return;
                    }
                    f2a q = q(this.y, str);
                    if (q == null) {
                        q = r(this.y, nk4.q(str, " "));
                        continue;
                    }
                    if (q != null) {
                        ((tx9) this.H).d(this.y, q.a, q.b, q.c, q.d, q.e);
                        return;
                    }
                }
            }
        }
    }

    public final void D(Editable editable) {
        cn[] cnVarArr;
        mm0 mm0Var = this.y;
        if (mm0Var != null && ky9.F3(mm0Var.b) && wz8.B(editable)) {
            yv9 yv9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = yv9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((yv9Var.getTextSize() * 0.85f) / 1.2f));
            for (j14 j14Var : (j14[]) editable.getSpans(0, editable.length(), j14.class)) {
                j14Var.b = 0.85f;
            }
            for (cn cnVar : (cn[]) editable.getSpans(0, editable.length(), cn.class)) {
                cnVar.replaceFontMetrics(fontMetricsInt);
                cnVar.setSize(max);
            }
        }
    }

    public final void F() {
        d2a d2aVar;
        int i;
        int i2;
        mm0 mm0Var = this.y;
        if (mm0Var != null && mm0Var.c > 0 && (d2aVar = this.H) != null) {
            int b = ((tx9) d2aVar).b(mm0Var);
            int a = ((tx9) this.H).a(this.y);
            mm0 mm0Var2 = this.y;
            if (mm0Var2.n) {
                if (mm0Var2.l <= 0) {
                    b = 0;
                } else {
                    b = cm.M(((i2 - 1) << 4) + 10);
                }
            }
            mm0 mm0Var3 = this.y;
            if (mm0Var3.o) {
                if (mm0Var3.m <= 0) {
                    a = 0;
                } else {
                    a = cm.M(((i - 1) << 4) + 10);
                }
            }
            if (b != getPaddingTop() || a != getPaddingBottom()) {
                setPadding(getPaddingLeft(), b, getPaddingRight(), a);
            }
        }
    }

    public final void G() {
        mm0 mm0Var = this.y;
        yv9 yv9Var = this.f;
        yv9 yv9Var2 = this.h;
        if (mm0Var != null && n(mm0Var.b) && (yv9Var.length() > 0 || yv9Var2.length() > 0)) {
            if (yv9Var2.getVisibility() != 0) {
                yv9Var2.setVisibility(0);
                requestLayout();
            }
        } else if (yv9Var2.getVisibility() != 8) {
            if (yv9Var2.isFocused()) {
                yv9Var.requestFocus();
            }
            yv9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        yv9 yv9Var = this.f;
        if (yv9Var.getText() != null) {
            Editable text = yv9Var.getText();
            int i2 = -1;
            if (m() && ((TL_iv.pageBlockBlockquote) this.y.b).collapsed && (layout = yv9Var.getLayout()) != null && layout.getLineCount() > 3 && (lineStart = layout.getLineStart(3)) < (i = text.length())) {
                i2 = lineStart;
            } else {
                i = -1;
            }
            if (i2 == this.U && i == this.V) {
                return;
            }
            this.W = true;
            try {
                ul ulVar = this.T;
                if (ulVar != null) {
                    text.removeSpan(ulVar);
                }
                if (i2 >= 0) {
                    ul ulVar2 = this.T;
                    if (ulVar2 == null) {
                        ulVar2 = new ul(this, (byte) 2);
                        this.T = ulVar2;
                    }
                    text.setSpan(ulVar2, i2, i, 33);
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
        yv9 yv9Var = this.h;
        if (yv9Var != null) {
            yv9Var.updateColors();
        }
        int i = j6c.A6;
        f6c f6cVar = this.a;
        this.d.setTextColor(j6c.u0(i, f6cVar));
        if (this.O != null) {
            int u0 = j6c.u0(j6c.xi, f6cVar);
            Drawable drawable = this.O;
            if (drawable != this.a0 || u0 != this.b0) {
                this.a0 = drawable;
                this.b0 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        ar9 ar9Var = this.N;
        if (ar9Var != null) {
            xjf.a(ar9Var, f6cVar);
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
            cm.E2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = j6c.c6;
            m7c.R(linearLayout3, j6c.V(j6c.u0(i, this.a), cm.M(3.0f), cm.M(3.0f)), null, m7c.M(i), this.a);
            this.s.setPadding(cm.M(6.0f), cm.M(2.0f), cm.M(2.0f), cm.M(2.0f));
            addView(this.s, zdf.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, zdf.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(2131230876);
            this.s.addView(this.x, zdf.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            p29 p29Var = ao2.a;
            synchronized (p29Var.a) {
                if (!p29Var.f) {
                    p29Var.b.execute(new k29(p29Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new y1a(this, (byte) 1));
            this.s.setOnLongClickListener(new Object());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = j6c.A6;
        int u0 = j6c.u0(i2, this.a);
        float f2 = 0.75f;
        if (TextUtils.isEmpty(str)) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        j6c.p1(f, u0);
        if (TextUtils.isEmpty(str)) {
            f2 = 0.5f;
        }
        i7c K = m7c.K(f2, i2);
        ImageView imageView2 = this.x;
        f6c f6cVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f3 = K.d;
        int P = m7c.P(i3, -1, 2, f3, f6cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        m7c.N(imageView2, 5, i3, -1, 2, f3, f6cVar, P, porterDuffColorFilter).h = mode;
        m7c.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(on6.M0(2131754002, null));
        } else {
            textView2.setText(rg7.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        Typeface typeface;
        mm0 mm0Var = this.y;
        boolean z = false;
        if (mm0Var != null && mm0Var.d > 0) {
            yv9 yv9Var = this.f;
            if (yv9Var.length() > 0 && (yv9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        if (z) {
            typeface = cm.o();
        } else {
            typeface = null;
        }
        this.d.setTypeface(typeface);
        mm0 mm0Var2 = this.y;
        if (mm0Var2 != null && mm0Var2.d > 0) {
            a(mm0Var2);
        }
    }

    public final void a(mm0 mm0Var) {
        int i;
        int c;
        int i2;
        mm0 mm0Var2;
        int i3;
        String h;
        int i4 = mm0Var.c;
        l69 l69Var = this.e;
        w8 w8Var = this.d;
        View view = this.c;
        if (i4 <= 0) {
            view.setVisibility(8);
            w8Var.setVisibility(8);
            l69Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = cm.M(24.0f) * (i4 - 1);
        view.setLayoutParams(layoutParams);
        if (i4 > 1) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (mm0Var.e) {
            w8Var.setVisibility(8);
            l69Var.setVisibility(0);
            ((CheckBoxBase) l69Var.b).f(-1, mm0Var.f, false);
            return;
        }
        l69Var.setVisibility(8);
        w8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) w8Var.getLayoutParams();
        if (mm0Var.d == 0) {
            c = cm.M(18.0f);
        } else {
            d2a d2aVar = this.H;
            if (d2aVar != null) {
                TextPaint paint = w8Var.getPaint();
                ArrayList arrayList = ((tx9) d2aVar).a.x3;
                int indexOf = arrayList.indexOf(mm0Var);
                if (indexOf >= 0 && (i2 = mm0Var.c) > 0 && mm0Var.d > 0) {
                    int i5 = indexOf;
                    while (i5 > 0) {
                        mm0 mm0Var3 = (mm0) arrayList.get(i5 - 1);
                        int i6 = mm0Var3.c;
                        if (i6 < i2 || (i6 == i2 && mm0Var3.d <= 0)) {
                            break;
                        }
                        i5--;
                    }
                    int i7 = indexOf + 1;
                    while (i7 < arrayList.size() && (i3 = (mm0Var2 = (mm0) arrayList.get(i7)).c) >= i2 && (i3 != i2 || mm0Var2.d > 0)) {
                        i7++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(cm.o());
                    float f = 0.0f;
                    while (i5 < i7) {
                        mm0 mm0Var4 = (mm0) arrayList.get(i5);
                        if (mm0Var4.c == i2 && mm0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(mm0Var4.d + "."));
                        }
                        i5++;
                    }
                    c = ny6.c(10.0f, (int) Math.ceil(f), cm.M(28.0f));
                } else {
                    c = ny6.c(10.0f, (int) Math.ceil(paint.measureText(cyb.h(new StringBuilder(), mm0Var.d, "."))), cm.M(28.0f));
                }
            } else {
                int M = cm.M(28.0f);
                TextPaint paint3 = w8Var.getPaint();
                c = ny6.c(10.0f, (int) Math.ceil(paint3.measureText(mm0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != c) {
            layoutParams2.width = c;
            w8Var.setLayoutParams(layoutParams2);
        }
        if (mm0Var.d == 0) {
            h = "";
        } else {
            h = cyb.h(new StringBuilder(), mm0Var.d, ".");
        }
        w8Var.setText(h);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.xi));
    }

    public final void d(defpackage.mm0 r27, defpackage.d2a r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g2a.d(mm0, d2a, boolean):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g2a.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (i() && this.P != null) {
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
                        d2a d2aVar = this.H;
                        if (d2aVar != null) {
                            ky9 ky9Var = ((tx9) d2aVar).a;
                            xw9 xw9Var = ky9Var.V3;
                            if (xw9Var != null) {
                                xw9Var.g();
                            }
                            ky9Var.t3.onContentChanged();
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
        mj4 mj4Var;
        int M;
        boolean z;
        if (i()) {
            yv9 yv9Var = this.h;
            if (yv9Var.getVisibility() == 0 && (layout = yv9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.P == null) {
                    this.P = new mj4(this);
                }
                boolean z2 = true;
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + yv9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + yv9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + yv9Var.getPaddingTop() + measuredHeight;
                int M2 = cm.M(3.333f);
                this.P.getClass();
                float y = ny6.y(16.0f, i, M2) - ((cm.M(23.66f) + mj4Var.a) + (cm.M(3.333f) << 1));
                this.P.getClass();
                int i3 = i2 - M2;
                float M3 = i3 - cm.M(17.66f);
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
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + cm.M(4.0f)) + M) + M2) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        mm0 mm0Var = this.y;
        if (mm0Var != null) {
            g(mm0Var.b);
        }
        yv9 yv9Var = this.h;
        if (yv9Var.getVisibility() != 0) {
            yv9Var.setVisibility(0);
            requestLayout();
        }
        yv9Var.P();
        yv9Var.setSelection(yv9Var.length());
    }

    public yv9 getAuthorEditText() {
        return this.h;
    }

    public yv9 getEditText() {
        return this.f;
    }

    public mm0 getRow() {
        return this.y;
    }

    public bu4 getStyleDelegate() {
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
        yv9 yv9Var = this.f;
        Layout layout2 = yv9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new i1a(layout2, yv9Var.getPaddingLeft() + yv9Var.getLeft() + linearLayout.getLeft(), yv9Var.getPaddingTop() + yv9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        yv9 yv9Var2 = this.h;
        if (yv9Var2.getVisibility() == 0 && (layout = yv9Var2.getLayout()) != null) {
            arrayList.add(new i1a(layout, yv9Var2.getPaddingLeft() + yv9Var2.getLeft(), yv9Var2.getPaddingTop() + yv9Var2.getTop(), (byte) 2));
        }
    }

    public final boolean l() {
        if (this.h.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        mm0 mm0Var = this.y;
        if (mm0Var != null && (mm0Var.b instanceof TL_iv.pageBlockBlockquote)) {
            return true;
        }
        return false;
    }

    public final void o(boolean z) {
        d2a d2aVar;
        this.f.setHint(getHint());
        if (!z && (d2aVar = this.H) != null) {
            ((tx9) d2aVar).a.t3.d(this, null);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        yv9 yv9Var = this.h;
        if (yv9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        yv9Var.layout(paddingLeft, measuredHeight, yv9Var.getMeasuredWidth() + paddingLeft, yv9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        yv9 yv9Var = this.h;
        if (yv9Var.getVisibility() == 8) {
            this.S = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        yv9Var.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
        int measuredHeight = linearLayout.getMeasuredHeight() + getPaddingTop();
        int paddingBottom = getPaddingBottom() + yv9Var.getMeasuredHeight() + measuredHeight;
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
            if (getBackground() instanceof qw9) {
                ((qw9) getBackground()).a(j6c.u0(j6c.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void v() {
        mm0 mm0Var = this.y;
        if (mm0Var != null && n(mm0Var.b)) {
            TL_iv.PageBlock pageBlock = this.y.b;
            TL_iv.RichText f = i2a.f(this.h.getText());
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
            mj4 mj4Var = this.P;
            if (mj4Var != null) {
                if (drawable != ((jo) mj4Var.e) && drawable != ((oh9) mj4Var.f)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void w() {
        mm0 mm0Var = this.y;
        if (mm0Var != null) {
            b(mm0Var.b, this.f.getText());
        }
    }
}
