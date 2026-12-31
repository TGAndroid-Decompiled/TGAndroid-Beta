package defpackage;

import android.content.Context;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import com.google.mlkit.nl.languageid.bundled.internal.ThickLanguageIdentifier;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class pjh extends gr2 {
    public ThickLanguageIdentifier d;
    public final Context e;
    public final phg f;

    public pjh(Context context, phg phgVar) {
        super((byte) 1);
        this.e = context;
        this.f = phgVar;
        phgVar.getClass();
    }

    @Override
    public final void h() {
        z6i.k(Thread.currentThread().equals(((AtomicReference) ((gk4) this.a).e).get()));
        if (this.d == null) {
            this.f.getClass();
            ThickLanguageIdentifier thickLanguageIdentifier = new ThickLanguageIdentifier(this.e);
            this.d = thickLanguageIdentifier;
            thickLanguageIdentifier.b();
        }
    }

    @Override
    public final void l() {
        z6i.k(Thread.currentThread().equals(((AtomicReference) ((gk4) this.a).e).get()));
        ThickLanguageIdentifier thickLanguageIdentifier = this.d;
        if (thickLanguageIdentifier != null) {
            thickLanguageIdentifier.c();
            this.d = null;
        }
    }

    public final String u(String str) {
        String str2;
        if (this.d == null) {
            h();
        }
        if (!str.isEmpty()) {
            ThickLanguageIdentifier thickLanguageIdentifier = this.d;
            z6i.h(thickLanguageIdentifier);
            ArrayList a = thickLanguageIdentifier.a(str, 0.5f);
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

    public final ArrayList v(String str) {
        if (this.d == null) {
            h();
        }
        ArrayList arrayList = new ArrayList();
        if (str.isEmpty()) {
            arrayList.add(new IdentifiedLanguage("und", 1.0f));
            return arrayList;
        }
        ThickLanguageIdentifier thickLanguageIdentifier = this.d;
        z6i.h(thickLanguageIdentifier);
        ArrayList a = thickLanguageIdentifier.a(str, 0.01f);
        int size = a.size();
        int i = 0;
        while (i < size) {
            Object obj = a.get(i);
            i++;
            IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage) obj;
            String str2 = identifiedLanguage.a;
            if (!"unknown".equals(str2)) {
                if ("iw".equals(str2)) {
                    str2 = "he";
                }
                arrayList.add(new IdentifiedLanguage(str2, identifiedLanguage.b));
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new IdentifiedLanguage("und", 1.0f));
        }
        return arrayList;
    }
}
