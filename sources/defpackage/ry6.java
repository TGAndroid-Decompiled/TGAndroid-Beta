package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class ry6 extends wxf {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public ry6(TL_iv.PageBlock pageBlock) {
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
    public final void a(gn0 gn0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(gn0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(b41 b41Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(b41Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(go2 go2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = uy6.l(go2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(z93 z93Var) {
        if (z93Var instanceof owb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(z93Var);
            w(textstrike);
        } else if (z93Var instanceof r76) {
            w(uy6.h(((r76) z93Var).g));
        } else {
            v(z93Var);
        }
    }

    @Override
    public final void e(k94 k94Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(k94Var);
        w(textitalic);
    }

    @Override
    public final void i(gy5 gy5Var) {
        w(y(gy5Var));
    }

    @Override
    public final void k(ck6 ck6Var) {
        if (ck6Var instanceof o76) {
            if (!this.c.texts.isEmpty()) {
                w(uy6.l("\n"));
            }
            w(uy6.h(((o76) ck6Var).g));
            w(uy6.l("\n"));
            return;
        }
        v(ck6Var);
    }

    @Override
    public final void l(jk6 jk6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(jk6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(pa8 pa8Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(pa8Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(pe8 pe8Var) {
        if (!this.c.texts.isEmpty()) {
            w(uy6.l("\n\n"));
        }
        v(pe8Var);
    }

    @Override
    public final void o(fod fodVar) {
        w(uy6.l(fodVar.g));
    }

    @Override
    public final void q(go2 go2Var) {
        w(uy6.l(go2Var.h));
    }

    @Override
    public final void r(k94 k94Var) {
        w(uy6.l("\n"));
    }

    @Override
    public final void s(gy5 gy5Var) {
        String str = gy5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(gy5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(gy5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(gy5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(k94 k94Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(uy6.l(str));
    }

    @Override
    public final void u(k94 k94Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(k94Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(ew6 ew6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(ew6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
