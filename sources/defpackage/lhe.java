package defpackage;

import android.content.Context;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import com.google.mlkit.nl.languageid.bundled.internal.ThickLanguageIdentifier;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class lhe extends qs2 {
    public ThickLanguageIdentifier d;
    public final Context e;
    public final dfd f;

    public lhe(Context context, dfd dfdVar) {
        super((byte) 1);
        this.e = context;
        this.f = dfdVar;
        dfdVar.getClass();
    }

    @Override
    public final void d() {
        u2f.k(Thread.currentThread().equals(((AtomicReference) ((qk4) this.a).d).get()));
        if (this.d == null) {
            this.f.getClass();
            ThickLanguageIdentifier thickLanguageIdentifier = new ThickLanguageIdentifier(this.e);
            this.d = thickLanguageIdentifier;
            thickLanguageIdentifier.b();
        }
    }

    @Override
    public final void e() {
        u2f.k(Thread.currentThread().equals(((AtomicReference) ((qk4) this.a).d).get()));
        ThickLanguageIdentifier thickLanguageIdentifier = this.d;
        if (thickLanguageIdentifier != null) {
            thickLanguageIdentifier.c();
            this.d = null;
        }
    }

    public final String h(String str) {
        String str2;
        if (this.d == null) {
            d();
        }
        if (!str.isEmpty()) {
            ThickLanguageIdentifier thickLanguageIdentifier = this.d;
            u2f.h(thickLanguageIdentifier);
            ArrayList a = thickLanguageIdentifier.a(str);
            int size = a.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = a.get(i);
                    i++;
                    IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage) obj;
                    if (!"unknown".equals(identifiedLanguage.a)) {
                        str2 = identifiedLanguage.a;
                        break;
                    }
                } else {
                    str2 = "";
                    break;
                }
            }
            if (str2.isEmpty()) {
                return "und";
            }
            if ("iw".equals(str2)) {
                return "he";
            }
            return str2;
        }
        return "und";
    }
}
