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
public final class hu9 extends FrameLayout implements tie, bhe {
    public eu9 H;
    public boolean I;
    public boolean J;
    public ep9 K;
    public String L;
    public int M;
    public ij9 N;
    public Drawable O;
    public qg4 P;
    public final RectF Q;
    public boolean R;
    public int S;
    public fm T;
    public int U;
    public int V;
    public boolean W;
    public final wie a;
    public Drawable a0;
    public final LinearLayout b;
    public int b0;
    public final View c;
    public boolean c0;
    public final u8 d;
    public final Paint d0;
    public final cu8 e;
    public final do9 f;
    public final do9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public nm0 y;

    public hu9(Context context, wie wieVar) {
        super(context);
        this.r = new ArrayList();
        this.Q = new RectF();
        this.U = -1;
        this.V = -1;
        this.d0 = new Paint(1);
        this.a = wieVar;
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
        linearLayout.addView(u8Var, nqh.o(18, -2));
        cu8 cu8Var = new cu8(context, wieVar);
        this.e = cu8Var;
        cu8Var.setVisibility(8);
        cu8Var.setOnClickListener(new zt9(this, (byte) 0));
        linearLayout.addView(cu8Var, nqh.o(18, -2));
        do9 do9Var = new do9(context, wieVar);
        this.f = do9Var;
        do9Var.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        do9Var.setListener(new cu9(this));
        do9Var.setDelegate(new lx3(this) {
            public final hu9 b;

            {
                this.b = this;
            }

            @Override
            public final void l() {
                byte b = r2;
                hu9 hu9Var = this.b;
                switch (b) {
                    case 0:
                        if (!hu9Var.W && hu9Var.y != null) {
                            hu9Var.K();
                            hu9.b(hu9Var.y.b, hu9Var.f.getText());
                            eu9 eu9Var = hu9Var.H;
                            if (eu9Var != null) {
                                ((wp9) eu9Var).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (hu9Var.y != null) {
                            hu9Var.v();
                            eu9 eu9Var2 = hu9Var.H;
                            if (eu9Var2 != null) {
                                ((wp9) eu9Var2).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        do9Var.setOnFocusChangeListener(new lu0(this, (byte) 17));
        linearLayout.addView(do9Var, nqh.l(1.0f, 0, -2));
        addView(linearLayout, nqh.e(-1, -2, 51));
        do9 do9Var2 = new do9(context, wieVar);
        this.h = do9Var2;
        do9Var2.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(1.0f));
        do9Var2.setAllowNewlines(false);
        do9Var2.setInputType(147457);
        do9Var2.setListener(new du9(this));
        do9Var2.setDelegate(new lx3(this) {
            public final hu9 b;

            {
                this.b = this;
            }

            @Override
            public final void l() {
                byte b = r2;
                hu9 hu9Var = this.b;
                switch (b) {
                    case 0:
                        if (!hu9Var.W && hu9Var.y != null) {
                            hu9Var.K();
                            hu9.b(hu9Var.y.b, hu9Var.f.getText());
                            eu9 eu9Var = hu9Var.H;
                            if (eu9Var != null) {
                                ((wp9) eu9Var).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (hu9Var.y != null) {
                            hu9Var.v();
                            eu9 eu9Var2 = hu9Var.H;
                            if (eu9Var2 != null) {
                                ((wp9) eu9Var2).a.f4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        do9Var2.setVisibility(8);
        addView(do9Var2, nqh.e(-1, -2, 51));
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
        pageBlock.text = ju9.f(charSequence);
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
                return ki6.M0(i, null);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return ki6.M0(2131753982, null);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                    return ki6.M0(2131753981, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                    return ki6.M0(2131753980, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                    return ki6.M0(2131753979, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                    return ki6.M0(2131753978, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    return ki6.M0(2131753972, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    return ki6.M0(2131753969, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    return ki6.M0(2131753969, null);
                }
                if (nm0Var.q) {
                    return ki6.M0(2131753968, null);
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

    public static boolean k(do9 do9Var, int i, int i2, int i3, int i4) {
        if (do9Var.length() != 0 || i3 < i || i3 > do9Var.getWidth() + i || i4 < i2 || i4 > do9Var.getHeight() + i2) {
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

    public static gu9 q(nm0 nm0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str != null && nm0Var != null) {
            String trim = str.trim();
            int i3 = 2;
            if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
                return new gu9(new TL_iv.pageBlockDivider(), 0, 0);
            }
            String lowerCase = trim.toLowerCase();
            if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
                return new gu9(u(charAt - '0'), nm0Var.c, nm0Var.d);
            }
            if (!lowerCase.equals("/code") && !lowerCase.equals("/pre") && !lowerCase.equals("/preformatted")) {
                if (lowerCase.equals("/footer")) {
                    return new gu9(new TL_iv.pageBlockFooter(), 0, 0);
                }
                if (!lowerCase.equals("/quote") && !lowerCase.equals("/blockquote")) {
                    if (lowerCase.equals("/pullquote")) {
                        TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                        pageblockpullquote.caption = new TL_iv.textEmpty();
                        return new gu9(pageblockpullquote, 0, 0);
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
                                return new gu9(t(i3, i), 0, 0);
                            }
                        }
                        i = 2;
                        return new gu9(t(i3, i), 0, 0);
                    } else {
                        return null;
                    }
                }
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new gu9(pageblockblockquote, 0, 0);
            }
            return new gu9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static gu9 r(nm0 nm0Var, String str) {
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
                        return new gu9(u(i2), nm0Var.c, nm0Var.d);
                    }
                    return null;
                } else if (z2) {
                    if (nm0Var.c == 0 && length == 2) {
                        char charAt2 = str.charAt(0);
                        if (charAt2 != '-' && charAt2 != '*' && charAt2 != '+') {
                            if (charAt2 == '|') {
                                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                                pageblockblockquote.caption = new TL_iv.textEmpty();
                                return new gu9(pageblockblockquote, 0, 0);
                            }
                        } else {
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            c(pageblockparagraph, "");
                            return new gu9(pageblockparagraph, 1, 0);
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
                        return new gu9(pageblockparagraph2, 1, 1);
                    } else if (nm0Var.c == 0 && length == 4) {
                        char charAt4 = str.charAt(0);
                        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
                            return new gu9(new TL_iv.pageBlockDivider(), 0, 0);
                        }
                        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
                            return new gu9(new TL_iv.pageBlockPreformatted(), 0, 0);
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

    public static gu9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new gu9(pageblockparagraph, 1, 0, true, z);
    }

    public static TL_iv.pageBlockTable t(int i, int i2) {
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.striped = false;
        pageblocktable.title = new TL_iv.textEmpty();
        pageblocktable.rows = new ArrayList<>();
        for (int i3 = 0; i3 < i; i3++) {
            rhc rhcVar = new rhc();
            rhcVar.cells = new ArrayList<>();
            for (int i4 = 0; i4 < i2; i4++) {
                rhcVar.cells.add(hee.f());
            }
            pageblocktable.rows.add(rhcVar);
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

    public static boolean x(do9 do9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = do9Var.getLayout();
        if (layout != null && do9Var.length() != 0) {
            int paddingLeft = i3 - (do9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (do9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = nm.M(24.0f);
                int max = Math.max(0, (do9Var.getWidth() - do9Var.getPaddingLeft()) - do9Var.getPaddingRight());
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
        return ju9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return ju9.r(pageBlock.text, pageBlock, true);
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
                ep9 ep9Var = new ep9(this, (byte) 1);
                this.K = ep9Var;
                postDelayed(ep9Var, 100L);
                return;
            }
        }
        this.M++;
        Editable text = this.f.getText();
        if (text != null) {
            for (yl2 yl2Var : (yl2[]) text.getSpans(0, text.length(), yl2.class)) {
                text.removeSpan(yl2Var);
            }
        }
        this.L = null;
    }

    public final void C(ln9 ln9Var) {
        if (this.H != null && this.y != null && ln9Var != null) {
            List<String> list = ln9Var.c;
            if (!list.isEmpty()) {
                for (String str : list) {
                    int p = p(str);
                    if (p != 0) {
                        ((wp9) this.H).c(this.y, p);
                        return;
                    }
                    gu9 q = q(this.y, str);
                    if (q == null) {
                        q = r(this.y, rh4.q(str, " "));
                        continue;
                    }
                    if (q != null) {
                        ((wp9) this.H).d(this.y, q.a, q.b, q.c, q.d, q.e);
                        return;
                    }
                }
            }
        }
    }

    public final void D(Editable editable) {
        nn[] nnVarArr;
        nm0 nm0Var = this.y;
        if (nm0Var != null && mq9.H3(nm0Var.b) && vs8.B(editable)) {
            do9 do9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = do9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((do9Var.getTextSize() * 0.85f) / 1.2f));
            for (kz3 kz3Var : (kz3[]) editable.getSpans(0, editable.length(), kz3.class)) {
                kz3Var.b = 0.85f;
            }
            for (nn nnVar : (nn[]) editable.getSpans(0, editable.length(), nn.class)) {
                nnVar.replaceFontMetrics(fontMetricsInt);
                nnVar.setSize(max);
            }
        }
    }

    public final void F() {
        eu9 eu9Var;
        int i;
        int i2;
        nm0 nm0Var = this.y;
        if (nm0Var != null && nm0Var.c > 0 && (eu9Var = this.H) != null) {
            int b = ((wp9) eu9Var).b(nm0Var);
            int a = ((wp9) this.H).a(this.y);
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
        do9 do9Var = this.f;
        do9 do9Var2 = this.h;
        if (nm0Var != null && n(nm0Var.b) && (do9Var.length() > 0 || do9Var2.length() > 0)) {
            if (do9Var2.getVisibility() != 0) {
                do9Var2.setVisibility(0);
                requestLayout();
            }
        } else if (do9Var2.getVisibility() != 8) {
            if (do9Var2.isFocused()) {
                do9Var.requestFocus();
            }
            do9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        do9 do9Var = this.f;
        if (do9Var.getText() != null) {
            Editable text = do9Var.getText();
            int i2 = -1;
            if (m() && ((TL_iv.pageBlockBlockquote) this.y.b).collapsed && (layout = do9Var.getLayout()) != null && layout.getLineCount() > 3 && (lineStart = layout.getLineStart(3)) < (i = text.length())) {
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
        do9 do9Var = this.h;
        if (do9Var != null) {
            do9Var.updateColors();
        }
        int i = aje.A6;
        wie wieVar = this.a;
        this.d.setTextColor(aje.u0(i, wieVar));
        if (this.O != null) {
            int u0 = aje.u0(aje.xi, wieVar);
            Drawable drawable = this.O;
            if (drawable != this.a0 || u0 != this.b0) {
                this.a0 = drawable;
                this.b0 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        ij9 ij9Var = this.N;
        if (ij9Var != null) {
            hwh.a(ij9Var, wieVar);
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
            int i = aje.c6;
            cke.R(linearLayout3, aje.W(aje.u0(i, this.a), nm.M(3.0f), nm.M(3.0f)), null, cke.M(i), this.a);
            this.s.setPadding(nm.M(6.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
            addView(this.s, nqh.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, nqh.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(2131230877);
            this.s.addView(this.x, nqh.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            kv8 kv8Var = fm2.a;
            synchronized (kv8Var.a) {
                if (!kv8Var.f) {
                    kv8Var.b.execute(new fv8(kv8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new zt9(this, (byte) 1));
            this.s.setOnLongClickListener(new Object());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = aje.A6;
        int u0 = aje.u0(i2, this.a);
        float f2 = 0.75f;
        if (TextUtils.isEmpty(str)) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        aje.q1(f, u0);
        if (TextUtils.isEmpty(str)) {
            f2 = 0.5f;
        }
        yje K = cke.K(f2, i2);
        ImageView imageView2 = this.x;
        wie wieVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f3 = K.d;
        int P = cke.P(i3, -1, 2, f3, wieVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        cke.N(imageView2, 5, i3, -1, 2, f3, wieVar, P, porterDuffColorFilter).h = mode;
        cke.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(ki6.M0(2131753970, null));
        } else {
            textView2.setText(ta7.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        Typeface typeface;
        nm0 nm0Var = this.y;
        boolean z = false;
        if (nm0Var != null && nm0Var.d > 0) {
            do9 do9Var = this.f;
            if (do9Var.length() > 0 && (do9Var.c(0, 1) & 1) != 0) {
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
        cu8 cu8Var = this.e;
        u8 u8Var = this.d;
        View view = this.c;
        if (i4 <= 0) {
            view.setVisibility(8);
            u8Var.setVisibility(8);
            cu8Var.setVisibility(8);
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
            cu8Var.setVisibility(0);
            ((CheckBoxBase) cu8Var.b).f(-1, nm0Var.f, false);
            return;
        }
        cu8Var.setVisibility(8);
        u8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) u8Var.getLayoutParams();
        if (nm0Var.d == 0) {
            e = nm.M(18.0f);
        } else {
            eu9 eu9Var = this.H;
            if (eu9Var != null) {
                TextPaint paint = u8Var.getPaint();
                ArrayList arrayList = ((wp9) eu9Var).a.w3;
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
                    e = ss6.e(10.0f, (int) Math.ceil(f), nm.M(28.0f));
                } else {
                    e = ss6.e(10.0f, (int) Math.ceil(paint.measureText(emb.k(new StringBuilder(), nm0Var.d, "."))), nm.M(28.0f));
                }
            } else {
                int M = nm.M(28.0f);
                TextPaint paint3 = u8Var.getPaint();
                e = ss6.e(10.0f, (int) Math.ceil(paint3.measureText(nm0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            u8Var.setLayoutParams(layoutParams2);
        }
        if (nm0Var.d == 0) {
            k = "";
        } else {
            k = emb.k(new StringBuilder(), nm0Var.d, ".");
        }
        u8Var.setText(k);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.xi));
    }

    public final void d(defpackage.nm0 r27, defpackage.eu9 r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu9.d(nm0, eu9, boolean):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu9.dispatchDraw(android.graphics.Canvas):void");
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
                        eu9 eu9Var = this.H;
                        if (eu9Var != null) {
                            mq9 mq9Var = ((wp9) eu9Var).a;
                            bp9 bp9Var = mq9Var.U3;
                            if (bp9Var != null) {
                                bp9Var.g();
                            }
                            mq9Var.s3.onContentChanged();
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
        qg4 qg4Var;
        int M;
        boolean z;
        if (j()) {
            do9 do9Var = this.h;
            if (do9Var.getVisibility() == 0 && (layout = do9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.P == null) {
                    this.P = new qg4(this);
                }
                boolean z2 = true;
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + do9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + do9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + do9Var.getPaddingTop() + measuredHeight;
                int M2 = nm.M(3.333f);
                this.P.getClass();
                float A = ss6.A(16.0f, i, M2) - ((nm.M(23.66f) + qg4Var.a) + (nm.M(3.333f) << 1));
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
        do9 do9Var = this.h;
        if (do9Var.getVisibility() != 0) {
            do9Var.setVisibility(0);
            requestLayout();
        }
        do9Var.P();
        do9Var.setSelection(do9Var.length());
    }

    public do9 getAuthorEditText() {
        return this.h;
    }

    public do9 getEditText() {
        return this.f;
    }

    public nm0 getRow() {
        return this.y;
    }

    public cr4 getStyleDelegate() {
        return this.f;
    }

    @Override
    public final void h(ArrayList arrayList) {
        Layout layout;
        do9 do9Var = this.f;
        Layout layout2 = do9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new kt9(layout2, do9Var.getPaddingLeft() + do9Var.getLeft() + linearLayout.getLeft(), do9Var.getPaddingTop() + do9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        do9 do9Var2 = this.h;
        if (do9Var2.getVisibility() == 0 && (layout = do9Var2.getLayout()) != null) {
            arrayList.add(new kt9(layout, do9Var2.getPaddingLeft() + do9Var2.getLeft(), do9Var2.getPaddingTop() + do9Var2.getTop(), (byte) 2));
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
        eu9 eu9Var;
        this.f.setHint(getHint());
        if (!z && (eu9Var = this.H) != null) {
            ((wp9) eu9Var).a.s3.c(this, null);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        do9 do9Var = this.h;
        if (do9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        do9Var.layout(paddingLeft, measuredHeight, do9Var.getMeasuredWidth() + paddingLeft, do9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        do9 do9Var = this.h;
        if (do9Var.getVisibility() == 8) {
            this.S = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        do9Var.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
        int measuredHeight = linearLayout.getMeasuredHeight() + getPaddingTop();
        int paddingBottom = getPaddingBottom() + do9Var.getMeasuredHeight() + measuredHeight;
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
            if (getBackground() instanceof uo9) {
                ((uo9) getBackground()).a(aje.u0(aje.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void v() {
        nm0 nm0Var = this.y;
        if (nm0Var != null && n(nm0Var.b)) {
            TL_iv.PageBlock pageBlock = this.y.b;
            TL_iv.RichText f = ju9.f(this.h.getText());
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
            qg4 qg4Var = this.P;
            if (qg4Var != null) {
                if (drawable != ((uo) qg4Var.e) && drawable != ((ca9) qg4Var.f)) {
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
