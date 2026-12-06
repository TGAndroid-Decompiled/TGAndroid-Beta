package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class pp6 extends vyd {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public pp6(TL_iv.PageBlock pageBlock) {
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
    public final void a(nl0 nl0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(nl0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(k21 k21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(k21Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(sl2 sl2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = sp6.l(sl2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(j73 j73Var) {
        if (j73Var instanceof nkb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(j73Var);
            w(textstrike);
        } else if (j73Var instanceof jz5) {
            w(sp6.h(((jz5) j73Var).g));
        } else {
            v(j73Var);
        }
    }

    @Override
    public final void e(x44 x44Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(x44Var);
        w(textitalic);
    }

    @Override
    public final void i(nq5 nq5Var) {
        w(y(nq5Var));
    }

    @Override
    public final void k(qb6 qb6Var) {
        if (qb6Var instanceof gz5) {
            if (!this.c.texts.isEmpty()) {
                w(sp6.l("\n"));
            }
            w(sp6.h(((gz5) qb6Var).g));
            w(sp6.l("\n"));
            return;
        }
        v(qb6Var);
    }

    @Override
    public final void l(xb6 xb6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(xb6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(q08 q08Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(q08Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(n48 n48Var) {
        if (!this.c.texts.isEmpty()) {
            w(sp6.l("\n\n"));
        }
        v(n48Var);
    }

    @Override
    public final void o(isb isbVar) {
        w(sp6.l(isbVar.g));
    }

    @Override
    public final void q(sl2 sl2Var) {
        w(sp6.l(sl2Var.h));
    }

    @Override
    public final void r(x44 x44Var) {
        w(sp6.l("\n"));
    }

    @Override
    public final void s(nq5 nq5Var) {
        String str = nq5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(nq5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(nq5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(nq5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(x44 x44Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(sp6.l(str));
    }

    @Override
    public final void u(x44 x44Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(x44Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(pn6 pn6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(pn6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
