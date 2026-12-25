package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class jy6 extends hde {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public jy6(TL_iv.PageBlock pageBlock) {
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
    public final void a(jn0 jn0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(jn0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(f41 f41Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(f41Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(mo2 mo2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = my6.l(mo2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(ga3 ga3Var) {
        if (ga3Var instanceof xvb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(ga3Var);
            w(textstrike);
        } else if (ga3Var instanceof w76) {
            w(my6.h(((w76) ga3Var).g));
        } else {
            v(ga3Var);
        }
    }

    @Override
    public final void e(o94 o94Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(o94Var);
        w(textitalic);
    }

    @Override
    public final void i(ly5 ly5Var) {
        w(y(ly5Var));
    }

    @Override
    public final void k(gk6 gk6Var) {
        if (gk6Var instanceof t76) {
            if (!this.c.texts.isEmpty()) {
                w(my6.l("\n"));
            }
            w(my6.h(((t76) gk6Var).g));
            w(my6.l("\n"));
            return;
        }
        v(gk6Var);
    }

    @Override
    public final void l(nk6 nk6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(nk6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(w98 w98Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(w98Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(ud8 ud8Var) {
        if (!this.c.texts.isEmpty()) {
            w(my6.l("\n\n"));
        }
        v(ud8Var);
    }

    @Override
    public final void o(u3c u3cVar) {
        w(my6.l(u3cVar.g));
    }

    @Override
    public final void q(mo2 mo2Var) {
        w(my6.l(mo2Var.h));
    }

    @Override
    public final void r(o94 o94Var) {
        w(my6.l("\n"));
    }

    @Override
    public final void s(ly5 ly5Var) {
        String str = ly5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(ly5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(ly5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(ly5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(o94 o94Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(my6.l(str));
    }

    @Override
    public final void u(o94 o94Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(o94Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(iw6 iw6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(iw6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
