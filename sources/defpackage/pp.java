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
public final class pp {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public pp(TextView textView) {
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
        op opVar = (op) this.f;
        Drawable checkMarkDrawable = opVar.getCheckMarkDrawable();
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
                    mutate.setState(opVar.getDrawableState());
                }
                opVar.setCheckMarkDrawable(mutate);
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
        wzb.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final jaa d() {
        Map.Entry entry;
        jaa jaaVar;
        Iterator it = ((a9a) this.f).iterator();
        do {
            w8a w8aVar = (w8a) it;
            if (w8aVar.hasNext()) {
                entry = (Map.Entry) w8aVar.next();
                entry.getClass();
                jaaVar = (jaa) entry.getValue();
            } else {
                return null;
            }
        } while (!j36.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return jaaVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, jaa jaaVar) {
        Object obj;
        jaaVar.getClass();
        a9a a9aVar = (a9a) this.f;
        x8a f = a9aVar.f(str);
        if (f != null) {
            obj = f.b;
        } else {
            x8a x8aVar = new x8a(str, jaaVar);
            a9aVar.d++;
            x8a x8aVar2 = a9aVar.b;
            if (x8aVar2 == null) {
                a9aVar.a = x8aVar;
                a9aVar.b = x8aVar;
            } else {
                x8aVar2.c = x8aVar;
                x8aVar.d = x8aVar2;
                a9aVar.b = x8aVar;
            }
            obj = null;
        }
        if (((jaa) obj) == null) {
            return;
        }
        nn6.k("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            wl9 wl9Var = (wl9) this.b;
            if (wl9Var == null) {
                wl9Var = new wl9(this);
            }
            this.b = wl9Var;
            try {
                ke6.class.getDeclaredConstructor(null);
                wl9 wl9Var2 = (wl9) this.b;
                if (wl9Var2 != null) {
                    wl9Var2.a.add(ke6.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = ke6.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        wzb.b("Can not perform this action after onSaveInstanceState");
    }

    public pp() {
        this.f = new a9a();
        this.e = true;
    }
}
