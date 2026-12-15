package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class pr6 extends z0e {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public pr6(TL_iv.PageBlock pageBlock) {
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
        textfixed.text = sr6.l(im2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(b83 b83Var) {
        if (b83Var instanceof qmb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(b83Var);
            w(textstrike);
        } else if (b83Var instanceof h16) {
            w(sr6.h(((h16) b83Var).g));
        } else {
            v(b83Var);
        }
    }

    @Override
    public final void e(n54 n54Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(n54Var);
        w(textitalic);
    }

    @Override
    public final void i(ls5 ls5Var) {
        w(y(ls5Var));
    }

    @Override
    public final void k(qd6 qd6Var) {
        if (qd6Var instanceof e16) {
            if (!this.c.texts.isEmpty()) {
                w(sr6.l("\n"));
            }
            w(sr6.h(((e16) qd6Var).g));
            w(sr6.l("\n"));
            return;
        }
        v(qd6Var);
    }

    @Override
    public final void l(xd6 xd6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(xd6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(m28 m28Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(m28Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(l68 l68Var) {
        if (!this.c.texts.isEmpty()) {
            w(sr6.l("\n\n"));
        }
        v(l68Var);
    }

    @Override
    public final void o(nub nubVar) {
        w(sr6.l(nubVar.g));
    }

    @Override
    public final void q(im2 im2Var) {
        w(sr6.l(im2Var.h));
    }

    @Override
    public final void r(n54 n54Var) {
        w(sr6.l("\n"));
    }

    @Override
    public final void s(ls5 ls5Var) {
        String str = ls5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(ls5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(ls5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(ls5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(n54 n54Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(sr6.l(str));
    }

    @Override
    public final void u(n54 n54Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(n54Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(pp6 pp6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(pp6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
