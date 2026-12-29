package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class at6 extends xrg {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public at6(TL_iv.PageBlock pageBlock) {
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
    public final void b(a31 a31Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(a31Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(sl2 sl2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = dt6.l(sl2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(e73 e73Var) {
        if (e73Var instanceof anb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(e73Var);
            w(textstrike);
        } else if (e73Var instanceof a26) {
            w(dt6.h(((a26) e73Var).g));
        } else {
            v(e73Var);
        }
    }

    @Override
    public final void e(v54 v54Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(v54Var);
        w(textitalic);
    }

    @Override
    public final void i(ts5 ts5Var) {
        w(y(ts5Var));
    }

    @Override
    public final void k(be6 be6Var) {
        if (be6Var instanceof x16) {
            if (!this.c.texts.isEmpty()) {
                w(dt6.l("\n"));
            }
            w(dt6.h(((x16) be6Var).g));
            w(dt6.l("\n"));
            return;
        }
        v(be6Var);
    }

    @Override
    public final void l(ie6 ie6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(ie6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(p48 p48Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(p48Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(n88 n88Var) {
        if (!this.c.texts.isEmpty()) {
            w(dt6.l("\n\n"));
        }
        v(n88Var);
    }

    @Override
    public final void o(nie nieVar) {
        w(dt6.l(nieVar.g));
    }

    @Override
    public final void q(sl2 sl2Var) {
        w(dt6.l(sl2Var.h));
    }

    @Override
    public final void r(v54 v54Var) {
        w(dt6.l("\n"));
    }

    @Override
    public final void s(ts5 ts5Var) {
        String str = ts5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(ts5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(ts5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(ts5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(v54 v54Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(dt6.l(str));
    }

    @Override
    public final void u(v54 v54Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(v54Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(rq6 rq6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(rq6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
