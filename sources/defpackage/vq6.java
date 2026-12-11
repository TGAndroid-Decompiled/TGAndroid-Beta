package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class vq6 extends hzd {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public vq6(TL_iv.PageBlock pageBlock) {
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
    public final void c(wl2 wl2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = yq6.l(wl2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(n73 n73Var) {
        if (n73Var instanceof elb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(n73Var);
            w(textstrike);
        } else if (n73Var instanceof l06) {
            w(yq6.h(((l06) n73Var).g));
        } else {
            v(n73Var);
        }
    }

    @Override
    public final void e(z44 z44Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(z44Var);
        w(textitalic);
    }

    @Override
    public final void i(qr5 qr5Var) {
        w(y(qr5Var));
    }

    @Override
    public final void k(uc6 uc6Var) {
        if (uc6Var instanceof i06) {
            if (!this.c.texts.isEmpty()) {
                w(yq6.l("\n"));
            }
            w(yq6.h(((i06) uc6Var).g));
            w(yq6.l("\n"));
            return;
        }
        v(uc6Var);
    }

    @Override
    public final void l(bd6 bd6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(bd6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(k18 k18Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(k18Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(k58 k58Var) {
        if (!this.c.texts.isEmpty()) {
            w(yq6.l("\n\n"));
        }
        v(k58Var);
    }

    @Override
    public final void o(zsb zsbVar) {
        w(yq6.l(zsbVar.g));
    }

    @Override
    public final void q(wl2 wl2Var) {
        w(yq6.l(wl2Var.h));
    }

    @Override
    public final void r(z44 z44Var) {
        w(yq6.l("\n"));
    }

    @Override
    public final void s(qr5 qr5Var) {
        String str = qr5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(qr5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(qr5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(qr5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(z44 z44Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(yq6.l(str));
    }

    @Override
    public final void u(z44 z44Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(z44Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(uo6 uo6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(uo6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
