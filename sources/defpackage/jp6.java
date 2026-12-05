package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class jp6 extends qyd {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public jp6(TL_iv.PageBlock pageBlock) {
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
    public final void a(hl0 hl0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(hl0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(f21 f21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(f21Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(nl2 nl2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = mp6.l(nl2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(f73 f73Var) {
        if (f73Var instanceof fkb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(f73Var);
            w(textstrike);
        } else if (f73Var instanceof ez5) {
            w(mp6.h(((ez5) f73Var).g));
        } else {
            v(f73Var);
        }
    }

    @Override
    public final void e(t44 t44Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(t44Var);
        w(textitalic);
    }

    @Override
    public final void i(gq5 gq5Var) {
        w(y(gq5Var));
    }

    @Override
    public final void k(lb6 lb6Var) {
        if (lb6Var instanceof bz5) {
            if (!this.c.texts.isEmpty()) {
                w(mp6.l("\n"));
            }
            w(mp6.h(((bz5) lb6Var).g));
            w(mp6.l("\n"));
            return;
        }
        v(lb6Var);
    }

    @Override
    public final void l(sb6 sb6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(sb6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(j08 j08Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(j08Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(h48 h48Var) {
        if (!this.c.texts.isEmpty()) {
            w(mp6.l("\n\n"));
        }
        v(h48Var);
    }

    @Override
    public final void o(bsb bsbVar) {
        w(mp6.l(bsbVar.g));
    }

    @Override
    public final void q(nl2 nl2Var) {
        w(mp6.l(nl2Var.h));
    }

    @Override
    public final void r(t44 t44Var) {
        w(mp6.l("\n"));
    }

    @Override
    public final void s(gq5 gq5Var) {
        String str = gq5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(gq5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(gq5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(gq5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(t44 t44Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(mp6.l(str));
    }

    @Override
    public final void u(t44 t44Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(t44Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(jn6 jn6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(jn6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
