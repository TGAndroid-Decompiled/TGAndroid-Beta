package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class rr6 extends j1e {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public rr6(TL_iv.PageBlock pageBlock) {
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
    public final void a(tl0 tl0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(tl0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(p21 p21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(p21Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(im2 im2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = ur6.l(im2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(b83 b83Var) {
        if (b83Var instanceof xmb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(b83Var);
            w(textstrike);
        } else if (b83Var instanceof j16) {
            w(ur6.h(((j16) b83Var).g));
        } else {
            v(b83Var);
        }
    }

    @Override
    public final void e(p54 p54Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(p54Var);
        w(textitalic);
    }

    @Override
    public final void i(ns5 ns5Var) {
        w(y(ns5Var));
    }

    @Override
    public final void k(sd6 sd6Var) {
        if (sd6Var instanceof g16) {
            if (!this.c.texts.isEmpty()) {
                w(ur6.l("\n"));
            }
            w(ur6.h(((g16) sd6Var).g));
            w(ur6.l("\n"));
            return;
        }
        v(sd6Var);
    }

    @Override
    public final void l(zd6 zd6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(zd6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(q28 q28Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(q28Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(o68 o68Var) {
        if (!this.c.texts.isEmpty()) {
            w(ur6.l("\n\n"));
        }
        v(o68Var);
    }

    @Override
    public final void o(uub uubVar) {
        w(ur6.l(uubVar.g));
    }

    @Override
    public final void q(im2 im2Var) {
        w(ur6.l(im2Var.h));
    }

    @Override
    public final void r(p54 p54Var) {
        w(ur6.l("\n"));
    }

    @Override
    public final void s(ns5 ns5Var) {
        String str = ns5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(ns5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(ns5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(ns5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(p54 p54Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(ur6.l(str));
    }

    @Override
    public final void u(p54 p54Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(p54Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(rp6 rp6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(rp6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
