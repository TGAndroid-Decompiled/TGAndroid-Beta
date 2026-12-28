package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class tr6 extends eog {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public tr6(TL_iv.PageBlock pageBlock) {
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
    public final void a(km0 km0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(km0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(z21 z21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(z21Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(rl2 rl2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = wr6.l(rl2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(d73 d73Var) {
        if (d73Var instanceof alb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(d73Var);
            w(textstrike);
        } else if (d73Var instanceof z16) {
            w(wr6.h(((z16) d73Var).g));
        } else {
            v(d73Var);
        }
    }

    @Override
    public final void e(u54 u54Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(u54Var);
        w(textitalic);
    }

    @Override
    public final void i(rs5 rs5Var) {
        w(y(rs5Var));
    }

    @Override
    public final void k(xd6 xd6Var) {
        if (xd6Var instanceof w16) {
            if (!this.c.texts.isEmpty()) {
                w(wr6.l("\n"));
            }
            w(wr6.h(((w16) xd6Var).g));
            w(wr6.l("\n"));
            return;
        }
        v(xd6Var);
    }

    @Override
    public final void l(ee6 ee6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(ee6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(y28 y28Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(y28Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(v68 v68Var) {
        if (!this.c.texts.isEmpty()) {
            w(wr6.l("\n\n"));
        }
        v(v68Var);
    }

    @Override
    public final void o(rfe rfeVar) {
        w(wr6.l(rfeVar.g));
    }

    @Override
    public final void q(rl2 rl2Var) {
        w(wr6.l(rl2Var.h));
    }

    @Override
    public final void r(u54 u54Var) {
        w(wr6.l("\n"));
    }

    @Override
    public final void s(rs5 rs5Var) {
        String str = rs5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(rs5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(rs5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(rs5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(u54 u54Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(wr6.l(str));
    }

    @Override
    public final void u(u54 u54Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(u54Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(wp6 wp6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(wp6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
