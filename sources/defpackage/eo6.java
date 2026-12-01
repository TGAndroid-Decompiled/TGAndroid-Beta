package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class eo6 extends yvd {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public eo6(TL_iv.PageBlock pageBlock) {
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
        textfixed.text = ho6.l(al2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(m63 m63Var) {
        if (m63Var instanceof vhb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(m63Var);
            w(textstrike);
        } else if (m63Var instanceof yx5) {
            w(ho6.h(((yx5) m63Var).g));
        } else {
            v(m63Var);
        }
    }

    @Override
    public final void e(x34 x34Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(x34Var);
        w(textitalic);
    }

    @Override
    public final void i(dp5 dp5Var) {
        w(y(dp5Var));
    }

    @Override
    public final void k(ga6 ga6Var) {
        if (ga6Var instanceof vx5) {
            if (!this.c.texts.isEmpty()) {
                w(ho6.l("\n"));
            }
            w(ho6.h(((vx5) ga6Var).g));
            w(ho6.l("\n"));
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
    public final void m(hy7 hy7Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(hy7Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(f28 f28Var) {
        if (!this.c.texts.isEmpty()) {
            w(ho6.l("\n\n"));
        }
        v(f28Var);
    }

    @Override
    public final void o(qpb qpbVar) {
        w(ho6.l(qpbVar.g));
    }

    @Override
    public final void q(al2 al2Var) {
        w(ho6.l(al2Var.h));
    }

    @Override
    public final void r(x34 x34Var) {
        w(ho6.l("\n"));
    }

    @Override
    public final void s(dp5 dp5Var) {
        String str = dp5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(dp5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(dp5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(dp5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(x34 x34Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(ho6.l(str));
    }

    @Override
    public final void u(x34 x34Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(x34Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(em6 em6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(em6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
