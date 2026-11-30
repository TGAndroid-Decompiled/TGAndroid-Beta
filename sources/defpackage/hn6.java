package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class hn6 extends yud {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public hn6(TL_iv.PageBlock pageBlock) {
        this.b = pageBlock;
    }

    public static TL_iv.RichText x(TL_iv.textConcat textconcat) {
        if (textconcat.texts.isEmpty()) {
            return new TL_iv.textEmpty();
        }
        if (textconcat.texts.size() == 1) {
            return textconcat.texts.get(0);
        }
        return textconcat;
    }

    @Override
    public final void a(jk0 jk0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(jk0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(h11 h11Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(h11Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(hk2 hk2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = kn6.l(hk2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(r53 r53Var) {
        if (r53Var instanceof tgb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(r53Var);
            w(textstrike);
        } else if (r53Var instanceof ax5) {
            w(kn6.h(((ax5) r53Var).g));
        } else {
            v(r53Var);
        }
    }

    @Override
    public final void e(b34 b34Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(b34Var);
        w(textitalic);
    }

    @Override
    public final void i(ho5 ho5Var) {
        w(y(ho5Var));
    }

    @Override
    public final void k(i96 i96Var) {
        if (i96Var instanceof xw5) {
            if (!this.c.texts.isEmpty()) {
                w(kn6.l("\n"));
            }
            w(kn6.h(((xw5) i96Var).g));
            w(kn6.l("\n"));
            return;
        }
        v(i96Var);
    }

    @Override
    public final void l(p96 p96Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(p96Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(gx7 gx7Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(gx7Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(e18 e18Var) {
        if (!this.c.texts.isEmpty()) {
            w(kn6.l("\n\n"));
        }
        v(e18Var);
    }

    @Override
    public final void o(nob nobVar) {
        w(kn6.l(nobVar.g));
    }

    @Override
    public final void q(hk2 hk2Var) {
        w(kn6.l(hk2Var.h));
    }

    @Override
    public final void r(b34 b34Var) {
        w(kn6.l("\n"));
    }

    @Override
    public final void s(ho5 ho5Var) {
        String str = ho5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(ho5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(ho5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(ho5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(b34 b34Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(kn6.l(str));
    }

    @Override
    public final void u(b34 b34Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(b34Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(hl6 hl6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(hl6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
