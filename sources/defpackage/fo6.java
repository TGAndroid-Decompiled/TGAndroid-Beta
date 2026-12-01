package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class fo6 extends bwd {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public fo6(TL_iv.PageBlock pageBlock) {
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
    public final void a(uk0 uk0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(uk0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(s11 s11Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(s11Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(al2 al2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = io6.l(al2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(m63 m63Var) {
        if (m63Var instanceof yhb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(m63Var);
            w(textstrike);
        } else if (m63Var instanceof zx5) {
            w(io6.h(((zx5) m63Var).g));
        } else {
            v(m63Var);
        }
    }

    @Override
    public final void e(y34 y34Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(y34Var);
        w(textitalic);
    }

    @Override
    public final void i(ep5 ep5Var) {
        w(y(ep5Var));
    }

    @Override
    public final void k(ga6 ga6Var) {
        if (ga6Var instanceof wx5) {
            if (!this.c.texts.isEmpty()) {
                w(io6.l("\n"));
            }
            w(io6.h(((wx5) ga6Var).g));
            w(io6.l("\n"));
            return;
        }
        v(ga6Var);
    }

    @Override
    public final void l(na6 na6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(na6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(ky7 ky7Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(ky7Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(i28 i28Var) {
        if (!this.c.texts.isEmpty()) {
            w(io6.l("\n\n"));
        }
        v(i28Var);
    }

    @Override
    public final void o(tpb tpbVar) {
        w(io6.l(tpbVar.g));
    }

    @Override
    public final void q(al2 al2Var) {
        w(io6.l(al2Var.h));
    }

    @Override
    public final void r(y34 y34Var) {
        w(io6.l("\n"));
    }

    @Override
    public final void s(ep5 ep5Var) {
        String str = ep5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(ep5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(ep5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(ep5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(y34 y34Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(io6.l(str));
    }

    @Override
    public final void u(y34 y34Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(y34Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(fm6 fm6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(fm6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
