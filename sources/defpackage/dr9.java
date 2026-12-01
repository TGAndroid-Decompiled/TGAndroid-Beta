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
public final class dr9 extends FrameLayout implements vsb, drb {
    public ar9 E;
    public boolean F;
    public boolean G;
    public xl9 H;
    public String I;
    public int J;
    public tf9 K;
    public Drawable L;
    public xd4 M;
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
    public final ysb a;
    public final Paint a0;
    public final LinearLayout b;
    public final View c;
    public final t8 d;
    public final hv8 e;
    public final wk9 f;
    public final wk9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public xk0 y;

    public dr9(Context context, ysb ysbVar) {
        super(context);
        this.r = new ArrayList();
        this.N = new RectF();
        this.R = -1;
        this.S = -1;
        this.a0 = new Paint(1);
        this.a = ysbVar;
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
        linearLayout.addView(t8Var, uxe.o(18, -2));
        hv8 hv8Var = new hv8(context, ysbVar);
        this.e = hv8Var;
        hv8Var.setVisibility(8);
        hv8Var.setOnClickListener(new vq9(this, (byte) 0));
        linearLayout.addView(hv8Var, uxe.o(18, -2));
        wk9 wk9Var = new wk9(context, ysbVar);
        this.f = wk9Var;
        wk9Var.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        wk9Var.setListener(new yq9(this));
        wk9Var.setDelegate(new ev3(this) {
            public final dr9 b;

            {
                this.b = this;
            }

            @Override
            public final void e() {
                byte b = r2;
                dr9 dr9Var = this.b;
                switch (b) {
                    case 0:
                        if (!dr9Var.T && dr9Var.y != null) {
                            dr9Var.K();
                            dr9.b(dr9Var.y.b, dr9Var.f.getText());
                            ar9 ar9Var = dr9Var.E;
                            if (ar9Var != null) {
                                ((rm9) ar9Var).a.c4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (dr9Var.y != null) {
                            dr9Var.v();
                            ar9 ar9Var2 = dr9Var.E;
                            if (ar9Var2 != null) {
                                ((rm9) ar9Var2).a.c4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        wk9Var.setOnFocusChangeListener(new ft0(this, (byte) 17));
        linearLayout.addView(wk9Var, uxe.l(1.0f, 0, -2));
        addView(linearLayout, uxe.e(-1, -2, 51));
        wk9 wk9Var2 = new wk9(context, ysbVar);
        this.h = wk9Var2;
        wk9Var2.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(1.0f));
        wk9Var2.setAllowNewlines(false);
        wk9Var2.setInputType(147457);
        wk9Var2.setListener(new zq9(this));
        wk9Var2.setDelegate(new ev3(this) {
            public final dr9 b;

            {
                this.b = this;
            }

            @Override
            public final void e() {
                byte b = r2;
                dr9 dr9Var = this.b;
                switch (b) {
                    case 0:
                        if (!dr9Var.T && dr9Var.y != null) {
                            dr9Var.K();
                            dr9.b(dr9Var.y.b, dr9Var.f.getText());
                            ar9 ar9Var = dr9Var.E;
                            if (ar9Var != null) {
                                ((rm9) ar9Var).a.c4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (dr9Var.y != null) {
                            dr9Var.v();
                            ar9 ar9Var2 = dr9Var.E;
                            if (ar9Var2 != null) {
                                ((rm9) ar9Var2).a.c4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        wk9Var2.setVisibility(8);
        addView(wk9Var2, uxe.e(-1, -2, 51));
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
        pageBlock.text = fr9.f(charSequence);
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
        xk0 xk0Var = this.y;
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                if (xk0Var.p) {
                    i = 2131753999;
                } else {
                    i = 2131754015;
                }
                return ve6.M0(i, null);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return ve6.M0(2131754014, null);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                    return ve6.M0(2131754013, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                    return ve6.M0(2131754012, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                    return ve6.M0(2131754011, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                    return ve6.M0(2131754010, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    return ve6.M0(2131754004, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    return ve6.M0(2131754001, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    return ve6.M0(2131754001, null);
                }
                if (xk0Var.q) {
                    return ve6.M0(2131754000, null);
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

    public static boolean j(wk9 wk9Var, int i, int i2, int i3, int i4) {
        if (wk9Var.length() != 0 || i3 < i || i3 > wk9Var.getWidth() + i || i4 < i2 || i4 > wk9Var.getHeight() + i2) {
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

    public static cr9 q(xk0 xk0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str != null && xk0Var != null) {
            String trim = str.trim();
            int i3 = 2;
            if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
                return new cr9(new TL_iv.pageBlockDivider(), 0, 0);
            }
            String lowerCase = trim.toLowerCase();
            if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
                return new cr9(u(charAt - '0'), xk0Var.c, xk0Var.d);
            }
            if (!lowerCase.equals("/code") && !lowerCase.equals("/pre") && !lowerCase.equals("/preformatted")) {
                if (lowerCase.equals("/footer")) {
                    return new cr9(new TL_iv.pageBlockFooter(), 0, 0);
                }
                if (!lowerCase.equals("/quote") && !lowerCase.equals("/blockquote")) {
                    if (lowerCase.equals("/pullquote")) {
                        TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                        pageblockpullquote.caption = new TL_iv.textEmpty();
                        return new cr9(pageblockpullquote, 0, 0);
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
                                return new cr9(t(i3, i), 0, 0);
                            }
                        }
                        i = 2;
                        return new cr9(t(i3, i), 0, 0);
                    } else {
                        return null;
                    }
                }
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new cr9(pageblockblockquote, 0, 0);
            }
            return new cr9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static cr9 r(xk0 xk0Var, String str) {
        int length;
        boolean z;
        char charAt;
        if (xk0Var != null && str != null && (length = str.length()) >= 2) {
            int i = length - 1;
            if (str.charAt(i) == ' ') {
                TL_iv.PageBlock pageBlock = xk0Var.b;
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
                        return new cr9(u(i2), xk0Var.c, xk0Var.d);
                    }
                    return null;
                } else if (z2) {
                    if (xk0Var.c == 0 && length == 2) {
                        char charAt2 = str.charAt(0);
                        if (charAt2 != '-' && charAt2 != '*' && charAt2 != '+') {
                            if (charAt2 == '|') {
                                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                                pageblockblockquote.caption = new TL_iv.textEmpty();
                                return new cr9(pageblockblockquote, 0, 0);
                            }
                        } else {
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            c(pageblockparagraph, "");
                            return new cr9(pageblockparagraph, 1, 0);
                        }
                    }
                    if (xk0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
                        return s(false);
                    }
                    if (xk0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
                        char charAt3 = str.charAt(1);
                        if (charAt3 == ' ') {
                            return s(false);
                        }
                        if (charAt3 == 'x' || charAt3 == 'X') {
                            return s(true);
                        }
                    }
                    if (xk0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
                        TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                        c(pageblockparagraph2, "");
                        return new cr9(pageblockparagraph2, 1, 1);
                    } else if (xk0Var.c == 0 && length == 4) {
                        char charAt4 = str.charAt(0);
                        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
                            return new cr9(new TL_iv.pageBlockDivider(), 0, 0);
                        }
                        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
                            return new cr9(new TL_iv.pageBlockPreformatted(), 0, 0);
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

    public static cr9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new cr9(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(dob.f());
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

    public static boolean x(wk9 wk9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = wk9Var.getLayout();
        if (layout != null && wk9Var.length() != 0) {
            int paddingLeft = i3 - (wk9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (wk9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = gl.M(24.0f);
                int max = Math.max(0, (wk9Var.getWidth() - wk9Var.getPaddingLeft()) - wk9Var.getPaddingRight());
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
        return fr9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return fr9.r(pageBlock.text, pageBlock, true);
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
        xk0 xk0Var = this.y;
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                xl9 xl9Var = new xl9(this, (byte) 1);
                this.H = xl9Var;
                postDelayed(xl9Var, 100L);
                return;
            }
        }
        this.J++;
        Editable text = this.f.getText();
        if (text != null) {
            for (il2 il2Var : (il2[]) text.getSpans(0, text.length(), il2.class)) {
                text.removeSpan(il2Var);
            }
        }
        this.I = null;
    }

    public final void C(ek9 ek9Var) {
        if (this.E != null && this.y != null && ek9Var != null) {
            List<String> list = ek9Var.c;
            if (!list.isEmpty()) {
                for (String str : list) {
                    int p = p(str);
                    if (p != 0) {
                        ((rm9) this.E).c(this.y, p);
                        return;
                    }
                    cr9 q = q(this.y, str);
                    if (q == null) {
                        q = r(this.y, of4.p(str, " "));
                        continue;
                    }
                    if (q != null) {
                        ((rm9) this.E).d(this.y, q.a, q.b, q.c, q.d, q.e);
                        return;
                    }
                }
            }
        }
    }

    public final void D(Editable editable) {
        gm[] gmVarArr;
        xk0 xk0Var = this.y;
        if (xk0Var != null && hn9.E3(xk0Var.b) && yo8.A(editable)) {
            wk9 wk9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = wk9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((wk9Var.getTextSize() * 0.85f) / 1.2f));
            for (ww3 ww3Var : (ww3[]) editable.getSpans(0, editable.length(), ww3.class)) {
                ww3Var.b = 0.85f;
            }
            for (gm gmVar : (gm[]) editable.getSpans(0, editable.length(), gm.class)) {
                gmVar.replaceFontMetrics(fontMetricsInt);
                gmVar.setSize(max);
            }
        }
    }

    public final void F() {
        ar9 ar9Var;
        int i;
        int i2;
        xk0 xk0Var = this.y;
        if (xk0Var != null && xk0Var.c > 0 && (ar9Var = this.E) != null) {
            int b = ((rm9) ar9Var).b(xk0Var);
            int a = ((rm9) this.E).a(this.y);
            xk0 xk0Var2 = this.y;
            if (xk0Var2.n) {
                if (xk0Var2.l <= 0) {
                    b = 0;
                } else {
                    b = gl.M(((i2 - 1) << 4) + 10);
                }
            }
            xk0 xk0Var3 = this.y;
            if (xk0Var3.o) {
                if (xk0Var3.m <= 0) {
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
        xk0 xk0Var = this.y;
        wk9 wk9Var = this.f;
        wk9 wk9Var2 = this.h;
        if (xk0Var != null && n(xk0Var.b) && (wk9Var.length() > 0 || wk9Var2.length() > 0)) {
            if (wk9Var2.getVisibility() != 0) {
                wk9Var2.setVisibility(0);
                requestLayout();
            }
        } else if (wk9Var2.getVisibility() != 8) {
            if (wk9Var2.isFocused()) {
                wk9Var.requestFocus();
            }
            wk9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        wk9 wk9Var = this.f;
        if (wk9Var.getText() != null) {
            Editable text = wk9Var.getText();
            int i2 = -1;
            if (m() && ((TL_iv.pageBlockBlockquote) this.y.b).collapsed && (layout = wk9Var.getLayout()) != null && layout.getLineCount() > 3 && (lineStart = layout.getLineStart(3)) < (i = text.length())) {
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
        wk9 wk9Var = this.h;
        if (wk9Var != null) {
            wk9Var.updateColors();
        }
        int i = ctb.G6;
        ysb ysbVar = this.a;
        this.d.setTextColor(ctb.v0(i, ysbVar));
        if (this.L != null) {
            int v0 = ctb.v0(ctb.Fi, ysbVar);
            Drawable drawable = this.L;
            if (drawable != this.U || v0 != this.V) {
                this.U = drawable;
                this.V = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
        }
        tf9 tf9Var = this.K;
        if (tf9Var != null) {
            m3f.a(tf9Var, ysbVar);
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
            int i = ctb.i6;
            aub.R(linearLayout3, ctb.Y(ctb.v0(i, this.a), gl.M(3.0f), gl.M(3.0f)), null, aub.M(i), this.a);
            this.s.setPadding(gl.M(6.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
            addView(this.s, uxe.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, uxe.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(2131230876);
            this.s.addView(this.x, uxe.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            nr8 nr8Var = pl2.a;
            synchronized (nr8Var.a) {
                if (!nr8Var.f) {
                    nr8Var.b.execute(new ir8(nr8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new vq9(this, (byte) 1));
            this.s.setOnLongClickListener(new Object());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = ctb.G6;
        int v0 = ctb.v0(i2, this.a);
        float f2 = 0.75f;
        if (TextUtils.isEmpty(str)) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        ctb.p1(f, v0);
        if (TextUtils.isEmpty(str)) {
            f2 = 0.5f;
        }
        wtb K = aub.K(f2, i2);
        ImageView imageView2 = this.x;
        ysb ysbVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f3 = K.d;
        int P = aub.P(i3, -1, 2, f3, ysbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        aub.N(imageView2, 5, i3, -1, 2, f3, ysbVar, P, porterDuffColorFilter).h = mode;
        aub.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(ve6.M0(2131754002, null));
        } else {
            textView2.setText(x77.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        Typeface typeface;
        xk0 xk0Var = this.y;
        boolean z = false;
        if (xk0Var != null && xk0Var.d > 0) {
            wk9 wk9Var = this.f;
            if (wk9Var.length() > 0 && (wk9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        if (z) {
            typeface = gl.o();
        } else {
            typeface = null;
        }
        this.d.setTypeface(typeface);
        xk0 xk0Var2 = this.y;
        if (xk0Var2 != null && xk0Var2.d > 0) {
            a(xk0Var2);
        }
    }

    public final void a(xk0 xk0Var) {
        int i;
        int e;
        int i2;
        xk0 xk0Var2;
        int i3;
        String k;
        int i4 = xk0Var.c;
        hv8 hv8Var = this.e;
        t8 t8Var = this.d;
        View view = this.c;
        if (i4 <= 0) {
            view.setVisibility(8);
            t8Var.setVisibility(8);
            hv8Var.setVisibility(8);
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
        if (xk0Var.e) {
            t8Var.setVisibility(8);
            hv8Var.setVisibility(0);
            ((CheckBoxBase) hv8Var.b).f(-1, xk0Var.f, false);
            return;
        }
        hv8Var.setVisibility(8);
        t8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) t8Var.getLayoutParams();
        if (xk0Var.d == 0) {
            e = gl.M(18.0f);
        } else {
            ar9 ar9Var = this.E;
            if (ar9Var != null) {
                TextPaint paint = t8Var.getPaint();
                ArrayList arrayList = ((rm9) ar9Var).a.t3;
                int indexOf = arrayList.indexOf(xk0Var);
                if (indexOf >= 0 && (i2 = xk0Var.c) > 0 && xk0Var.d > 0) {
                    int i5 = indexOf;
                    while (i5 > 0) {
                        xk0 xk0Var3 = (xk0) arrayList.get(i5 - 1);
                        int i6 = xk0Var3.c;
                        if (i6 < i2 || (i6 == i2 && xk0Var3.d <= 0)) {
                            break;
                        }
                        i5--;
                    }
                    int i7 = indexOf + 1;
                    while (i7 < arrayList.size() && (i3 = (xk0Var2 = (xk0) arrayList.get(i7)).c) >= i2 && (i3 != i2 || xk0Var2.d > 0)) {
                        i7++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(gl.o());
                    float f = 0.0f;
                    while (i5 < i7) {
                        xk0 xk0Var4 = (xk0) arrayList.get(i5);
                        if (xk0Var4.c == i2 && xk0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(xk0Var4.d + "."));
                        }
                        i5++;
                    }
                    e = sw6.e(10.0f, (int) Math.ceil(f), gl.M(28.0f));
                } else {
                    e = sw6.e(10.0f, (int) Math.ceil(paint.measureText(mm9.k(new StringBuilder(), xk0Var.d, "."))), gl.M(28.0f));
                }
            } else {
                int M = gl.M(28.0f);
                TextPaint paint3 = t8Var.getPaint();
                e = sw6.e(10.0f, (int) Math.ceil(paint3.measureText(xk0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            t8Var.setLayoutParams(layoutParams2);
        }
        if (xk0Var.d == 0) {
            k = "";
        } else {
            k = mm9.k(new StringBuilder(), xk0Var.d, ".");
        }
        t8Var.setText(k);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Fi));
    }

    public final void d(defpackage.xk0 r27, defpackage.ar9 r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr9.d(xk0, ar9, boolean):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr9.dispatchDraw(android.graphics.Canvas):void");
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
                        ar9 ar9Var = this.E;
                        if (ar9Var != null) {
                            hn9 hn9Var = ((rm9) ar9Var).a;
                            ul9 ul9Var = hn9Var.R3;
                            if (ul9Var != null) {
                                ul9Var.g();
                            }
                            hn9Var.p3.onContentChanged();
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
        xd4 xd4Var;
        int M;
        boolean z;
        if (i()) {
            wk9 wk9Var = this.h;
            if (wk9Var.getVisibility() == 0 && (layout = wk9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.M == null) {
                    this.M = new xd4(this);
                }
                boolean z2 = true;
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + wk9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + wk9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + wk9Var.getPaddingTop() + measuredHeight;
                int M2 = gl.M(3.333f);
                this.M.getClass();
                float y = sw6.y(16.0f, i, M2) - ((gl.M(23.66f) + xd4Var.a) + (gl.M(3.333f) << 1));
                this.M.getClass();
                int i3 = i2 - M2;
                float M3 = i3 - gl.M(17.66f);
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
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + gl.M(4.0f)) + M) + M2) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        xk0 xk0Var = this.y;
        if (xk0Var != null) {
            g(xk0Var.b);
        }
        wk9 wk9Var = this.h;
        if (wk9Var.getVisibility() != 0) {
            wk9Var.setVisibility(0);
            requestLayout();
        }
        wk9Var.O();
        wk9Var.setSelection(wk9Var.length());
    }

    public wk9 getAuthorEditText() {
        return this.h;
    }

    public wk9 getEditText() {
        return this.f;
    }

    public xk0 getRow() {
        return this.y;
    }

    public ko4 getStyleDelegate() {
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
        wk9 wk9Var = this.f;
        Layout layout2 = wk9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new eq9(layout2, wk9Var.getPaddingLeft() + wk9Var.getLeft() + linearLayout.getLeft(), wk9Var.getPaddingTop() + wk9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        wk9 wk9Var2 = this.h;
        if (wk9Var2.getVisibility() == 0 && (layout = wk9Var2.getLayout()) != null) {
            arrayList.add(new eq9(layout, wk9Var2.getPaddingLeft() + wk9Var2.getLeft(), wk9Var2.getPaddingTop() + wk9Var2.getTop(), (byte) 2));
        }
    }

    public final boolean l() {
        if (this.h.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        xk0 xk0Var = this.y;
        if (xk0Var != null && (xk0Var.b instanceof TL_iv.pageBlockBlockquote)) {
            return true;
        }
        return false;
    }

    public final void o(boolean z) {
        ar9 ar9Var;
        this.f.setHint(getHint());
        if (!z && (ar9Var = this.E) != null) {
            ((rm9) ar9Var).a.p3.b(this, null);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        wk9 wk9Var = this.h;
        if (wk9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        wk9Var.layout(paddingLeft, measuredHeight, wk9Var.getMeasuredWidth() + paddingLeft, wk9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        wk9 wk9Var = this.h;
        if (wk9Var.getVisibility() == 8) {
            this.P = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        wk9Var.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
        int measuredHeight = linearLayout.getMeasuredHeight() + getPaddingTop();
        int paddingBottom = getPaddingBottom() + wk9Var.getMeasuredHeight() + measuredHeight;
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
            if (getBackground() instanceof nl9) {
                ((nl9) getBackground()).a(ctb.v0(ctb.d6, this.a));
                invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void v() {
        xk0 xk0Var = this.y;
        if (xk0Var != null && n(xk0Var.b)) {
            TL_iv.PageBlock pageBlock = this.y.b;
            TL_iv.RichText f = fr9.f(this.h.getText());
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
            xd4 xd4Var = this.M;
            if (xd4Var != null) {
                if (drawable != ((gn) xd4Var.e) && drawable != ((e69) xd4Var.f)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void w() {
        xk0 xk0Var = this.y;
        if (xk0Var != null) {
            b(xk0Var.b, this.f.getText());
        }
    }
}
