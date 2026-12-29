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
public final class aq {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public aq(TextView textView) {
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
        zp zpVar = (zp) this.f;
        Drawable checkMarkDrawable = zpVar.getCheckMarkDrawable();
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
                    mutate.setState(zpVar.getDrawableState());
                }
                zpVar.setCheckMarkDrawable(mutate);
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
        rfe.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final u3a d() {
        Map.Entry entry;
        u3a u3aVar;
        Iterator it = ((k2a) this.f).iterator();
        do {
            g2a g2aVar = (g2a) it;
            if (g2aVar.hasNext()) {
                entry = (Map.Entry) g2aVar.next();
                entry.getClass();
                u3aVar = (u3a) entry.getValue();
            } else {
                return null;
            }
        } while (!vy5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return u3aVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, u3a u3aVar) {
        Object obj;
        u3aVar.getClass();
        k2a k2aVar = (k2a) this.f;
        h2a c = k2aVar.c(str);
        if (c != null) {
            obj = c.b;
        } else {
            h2a h2aVar = new h2a(str, u3aVar);
            k2aVar.d++;
            h2a h2aVar2 = k2aVar.b;
            if (h2aVar2 == null) {
                k2aVar.a = h2aVar;
                k2aVar.b = h2aVar;
            } else {
                h2aVar2.c = h2aVar;
                h2aVar.d = h2aVar2;
                k2aVar.b = h2aVar;
            }
            obj = null;
        }
        if (((u3a) obj) == null) {
            return;
        }
        ej6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            yf9 yf9Var = (yf9) this.b;
            if (yf9Var == null) {
                yf9Var = new yf9(this);
            }
            this.b = yf9Var;
            try {
                n96.class.getDeclaredConstructor(null);
                yf9 yf9Var2 = (yf9) this.b;
                if (yf9Var2 != null) {
                    yf9Var2.a.add(n96.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = n96.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        rfe.b("Can not perform this action after onSaveInstanceState");
    }

    public aq() {
        this.f = new k2a();
        this.e = true;
    }
}
