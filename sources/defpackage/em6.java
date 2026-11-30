package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class em6 extends wsd {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public em6(TL_iv.PageBlock pageBlock) {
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
    public final void a(jk0 jk0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(jk0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(h11 h11Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(h11Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(gk2 gk2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = hm6.l(gk2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(p53 p53Var) {
        if (p53Var instanceof mfb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(p53Var);
            w(textstrike);
        } else if (p53Var instanceof xv5) {
            w(hm6.h(((xv5) p53Var).g));
        } else {
            v(p53Var);
        }
    }

    @Override
    public final void e(y24 y24Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(y24Var);
        w(textitalic);
    }

    @Override
    public final void i(dn5 dn5Var) {
        w(y(dn5Var));
    }

    @Override
    public final void k(f86 f86Var) {
        if (f86Var instanceof uv5) {
            if (!this.c.texts.isEmpty()) {
                w(hm6.l("\n"));
            }
            w(hm6.h(((uv5) f86Var).g));
            w(hm6.l("\n"));
            return;
        }
        v(f86Var);
    }

    @Override
    public final void l(m86 m86Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(m86Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(zv7 zv7Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(zv7Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(xz7 xz7Var) {
        if (!this.c.texts.isEmpty()) {
            w(hm6.l("\n\n"));
        }
        v(xz7Var);
    }

    @Override
    public final void o(fnb fnbVar) {
        w(hm6.l(fnbVar.g));
    }

    @Override
    public final void q(gk2 gk2Var) {
        w(hm6.l(gk2Var.h));
    }

    @Override
    public final void r(y24 y24Var) {
        w(hm6.l("\n"));
    }

    @Override
    public final void s(dn5 dn5Var) {
        String str = dn5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(dn5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(dn5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(dn5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(y24 y24Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(hm6.l(str));
    }

    @Override
    public final void u(y24 y24Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(y24Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(dk6 dk6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(dk6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
