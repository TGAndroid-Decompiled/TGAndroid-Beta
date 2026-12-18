package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class ox6 extends ube {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public ox6(TL_iv.PageBlock pageBlock) {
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
    public final void a(jm0 jm0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(jm0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(h31 h31Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(h31Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(ln2 ln2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = rx6.l(ln2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(e93 e93Var) {
        if (e93Var instanceof uub) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(e93Var);
            w(textstrike);
        } else if (e93Var instanceof r66) {
            w(rx6.h(((r66) e93Var).g));
        } else {
            v(e93Var);
        }
    }

    @Override
    public final void e(j84 j84Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(j84Var);
        w(textitalic);
    }

    @Override
    public final void i(ix5 ix5Var) {
        w(y(ix5Var));
    }

    @Override
    public final void k(zi6 zi6Var) {
        if (zi6Var instanceof o66) {
            if (!this.c.texts.isEmpty()) {
                w(rx6.l("\n"));
            }
            w(rx6.h(((o66) zi6Var).g));
            w(rx6.l("\n"));
            return;
        }
        v(zi6Var);
    }

    @Override
    public final void l(gj6 gj6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(gj6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(e98 e98Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(e98Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(fd8 fd8Var) {
        if (!this.c.texts.isEmpty()) {
            w(rx6.l("\n\n"));
        }
        v(fd8Var);
    }

    @Override
    public final void o(z2c z2cVar) {
        w(rx6.l(z2cVar.g));
    }

    @Override
    public final void q(ln2 ln2Var) {
        w(rx6.l(ln2Var.h));
    }

    @Override
    public final void r(j84 j84Var) {
        w(rx6.l("\n"));
    }

    @Override
    public final void s(ix5 ix5Var) {
        String str = ix5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(ix5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(ix5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(ix5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(j84 j84Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(rx6.l(str));
    }

    @Override
    public final void u(j84 j84Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(j84Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(bv6 bv6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(bv6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
