package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class sr6 extends l1e {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public sr6(TL_iv.PageBlock pageBlock) {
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
        textfixed.text = vr6.l(im2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(b83 b83Var) {
        if (b83Var instanceof anb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(b83Var);
            w(textstrike);
        } else if (b83Var instanceof k16) {
            w(vr6.h(((k16) b83Var).g));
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
    public final void i(os5 os5Var) {
        w(y(os5Var));
    }

    @Override
    public final void k(td6 td6Var) {
        if (td6Var instanceof h16) {
            if (!this.c.texts.isEmpty()) {
                w(vr6.l("\n"));
            }
            w(vr6.h(((h16) td6Var).g));
            w(vr6.l("\n"));
            return;
        }
        v(td6Var);
    }

    @Override
    public final void l(ae6 ae6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(ae6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(r28 r28Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(r28Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(p68 p68Var) {
        if (!this.c.texts.isEmpty()) {
            w(vr6.l("\n\n"));
        }
        v(p68Var);
    }

    @Override
    public final void o(wub wubVar) {
        w(vr6.l(wubVar.g));
    }

    @Override
    public final void q(im2 im2Var) {
        w(vr6.l(im2Var.h));
    }

    @Override
    public final void r(q54 q54Var) {
        w(vr6.l("\n"));
    }

    @Override
    public final void s(os5 os5Var) {
        String str = os5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(os5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(os5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(os5Var);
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
        w(vr6.l(str));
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

    public final TL_iv.RichText y(sp6 sp6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(sp6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
