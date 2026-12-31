package defpackage;
public final class fp6 extends mzg {
    public int a;
    public final wjc b;
    public dsc c = new urc();

    public fp6(wjc wjcVar) {
        this.b = wjcVar;
    }

    public static urc x(dsc dscVar) {
        if (dscVar.texts.isEmpty()) {
            return new urc();
        }
        if (dscVar.texts.size() == 1) {
            return dscVar.texts.get(0);
        }
        return dscVar;
    }

    @Override
    public final void a(em0 em0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(em0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(o21 o21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(o21Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(fk2 fk2Var) {
        urc urcVar = new urc();
        urcVar.text = ip6.l(fk2Var.h);
        w(urcVar);
    }

    @Override
    public final void d(o53 o53Var) {
        if (o53Var instanceof rfb) {
            urc urcVar = new urc();
            urcVar.text = y(o53Var);
            w(urcVar);
        } else if (o53Var instanceof py5) {
            w(ip6.h(((py5) o53Var).g));
        } else {
            v(o53Var);
        }
    }

    @Override
    public final void e(x34 x34Var) {
        urc urcVar = new urc();
        urcVar.text = y(x34Var);
        w(urcVar);
    }

    @Override
    public final void i(mp5 mp5Var) {
        w(y(mp5Var));
    }

    @Override
    public final void k(na6 na6Var) {
        if (na6Var instanceof my5) {
            if (!this.c.texts.isEmpty()) {
                w(ip6.l("\n"));
            }
            w(ip6.h(((my5) na6Var).g));
            w(ip6.l("\n"));
            return;
        }
        v(na6Var);
    }

    @Override
    public final void l(ua6 ua6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(ua6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(f08 f08Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(f08Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(d48 d48Var) {
        if (!this.c.texts.isEmpty()) {
            w(ip6.l("\n\n"));
        }
        v(d48Var);
    }

    @Override
    public final void o(pre preVar) {
        w(ip6.l(preVar.g));
    }

    @Override
    public final void q(fk2 fk2Var) {
        w(ip6.l(fk2Var.h));
    }

    @Override
    public final void r(x34 x34Var) {
        w(ip6.l("\n"));
    }

    @Override
    public final void s(mp5 mp5Var) {
        String str = mp5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            urc urcVar = new urc();
            urcVar.text = y(mp5Var);
            urcVar.email = trim.substring(7);
            w(urcVar);
        } else if (trim.startsWith("tel:")) {
            ?? urcVar2 = new urc();
            urcVar2.text = y(mp5Var);
            urcVar2.phone = trim.substring(4);
            w(urcVar2);
        } else {
            urc urcVar3 = new urc();
            urcVar3.text = y(mp5Var);
            urcVar3.url = trim;
            w(urcVar3);
        }
    }

    @Override
    public final void t(x34 x34Var) {
        String str;
        if (this.b instanceof dkc) {
            str = "\n";
        } else {
            str = " ";
        }
        w(ip6.l(str));
    }

    @Override
    public final void u(x34 x34Var) {
        urc urcVar = new urc();
        urcVar.text = y(x34Var);
        w(urcVar);
    }

    public final void w(urc urcVar) {
        this.c.texts.add(urcVar);
    }

    public final urc y(an6 an6Var) {
        dsc dscVar = this.c;
        this.c = new urc();
        v(an6Var);
        urc x = x(this.c);
        this.c = dscVar;
        return x;
    }
}
