package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class ur6 extends n1e {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public ur6(TL_iv.PageBlock pageBlock) {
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
        textfixed.text = xr6.l(im2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(b83 b83Var) {
        if (b83Var instanceof cnb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(b83Var);
            w(textstrike);
        } else if (b83Var instanceof m16) {
            w(xr6.h(((m16) b83Var).g));
        } else {
            v(b83Var);
        }
    }

    @Override
    public final void e(q54 q54Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(q54Var);
        w(textitalic);
    }

    @Override
    public final void i(qs5 qs5Var) {
        w(y(qs5Var));
    }

    @Override
    public final void k(vd6 vd6Var) {
        if (vd6Var instanceof j16) {
            if (!this.c.texts.isEmpty()) {
                w(xr6.l("\n"));
            }
            w(xr6.h(((j16) vd6Var).g));
            w(xr6.l("\n"));
            return;
        }
        v(vd6Var);
    }

    @Override
    public final void l(ce6 ce6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(ce6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(u28 u28Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(u28Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(r68 r68Var) {
        if (!this.c.texts.isEmpty()) {
            w(xr6.l("\n\n"));
        }
        v(r68Var);
    }

    @Override
    public final void o(yub yubVar) {
        w(xr6.l(yubVar.g));
    }

    @Override
    public final void q(im2 im2Var) {
        w(xr6.l(im2Var.h));
    }

    @Override
    public final void r(q54 q54Var) {
        w(xr6.l("\n"));
    }

    @Override
    public final void s(qs5 qs5Var) {
        String str = qs5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(qs5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(qs5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(qs5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(q54 q54Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(xr6.l(str));
    }

    @Override
    public final void u(q54 q54Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(q54Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(up6 up6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(up6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
