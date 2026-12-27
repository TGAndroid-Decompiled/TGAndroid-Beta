package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.CompoundButton;
import android.widget.TextView;
import java.util.Iterator;
import java.util.Map;
public final class nq {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public nq(TextView textView) {
        this.a = null;
        this.b = null;
        this.c = false;
        this.d = false;
        this.f = textView;
    }

    public final void a() {
        CompoundButton compoundButton = (CompoundButton) this.f;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.c || this.d) {
                Drawable mutate = buttonDrawable.mutate();
                if (this.c) {
                    mutate.setTintList((ColorStateList) this.a);
                }
                if (this.d) {
                    mutate.setTintMode((PorterDuff.Mode) this.b);
                }
                if (mutate.isStateful()) {
                    mutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(mutate);
            }
        }
    }

    public final void b() {
        mq mqVar = (mq) this.f;
        Drawable checkMarkDrawable = mqVar.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.c || this.d) {
                Drawable mutate = checkMarkDrawable.mutate();
                if (this.c) {
                    mutate.setTintList((ColorStateList) this.a);
                }
                if (this.d) {
                    mutate.setTintMode((PorterDuff.Mode) this.b);
                }
                if (mutate.isStateful()) {
                    mutate.setState(mqVar.getDrawableState());
                }
                mqVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (this.d) {
            Bundle bundle = (Bundle) this.a;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            Bundle bundle3 = (Bundle) this.a;
            if (bundle3 != null) {
                bundle3.remove(str);
            }
            Bundle bundle4 = (Bundle) this.a;
            if (bundle4 != null && !bundle4.isEmpty()) {
                return bundle2;
            }
            this.a = null;
            return bundle2;
        }
        dld.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final pba d() {
        Map.Entry entry;
        pba pbaVar;
        Iterator it = ((gaa) this.f).iterator();
        do {
            caa caaVar = (caa) it;
            if (caaVar.hasNext()) {
                entry = (Map.Entry) caaVar.next();
                entry.getClass();
                pbaVar = (pba) entry.getValue();
            } else {
                return null;
            }
        } while (!i46.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return pbaVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nq.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, pba pbaVar) {
        Object obj;
        pbaVar.getClass();
        gaa gaaVar = (gaa) this.f;
        daa c = gaaVar.c(str);
        if (c != null) {
            obj = c.b;
        } else {
            daa daaVar = new daa(str, pbaVar);
            gaaVar.d++;
            daa daaVar2 = gaaVar.b;
            if (daaVar2 == null) {
                gaaVar.a = daaVar;
                gaaVar.b = daaVar;
            } else {
                daaVar2.c = daaVar;
                daaVar.d = daaVar2;
                gaaVar.b = daaVar;
            }
            obj = null;
        }
        if (((pba) obj) == null) {
            return;
        }
        po6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            kn9 kn9Var = (kn9) this.b;
            if (kn9Var == null) {
                kn9Var = new kn9(this);
            }
            this.b = kn9Var;
            try {
                lf6.class.getDeclaredConstructor(null);
                kn9 kn9Var2 = (kn9) this.b;
                if (kn9Var2 != null) {
                    kn9Var2.a.add(lf6.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = lf6.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        dld.b("Can not perform this action after onSaveInstanceState");
    }

    public nq() {
        this.f = new gaa();
        this.e = true;
    }
}
