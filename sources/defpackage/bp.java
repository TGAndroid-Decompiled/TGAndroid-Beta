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
public final class bp {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public bp(TextView textView) {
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
        ap apVar = (ap) this.f;
        Drawable checkMarkDrawable = apVar.getCheckMarkDrawable();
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
                    mutate.setState(apVar.getDrawableState());
                }
                apVar.setCheckMarkDrawable(mutate);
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
        xob.c("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final l0a d() {
        Map.Entry entry;
        l0a l0aVar;
        Iterator it = ((fz9) this.f).iterator();
        do {
            bz9 bz9Var = (bz9) it;
            if (bz9Var.hasNext()) {
                entry = (Map.Entry) bz9Var.next();
                entry.getClass();
                l0aVar = (l0a) entry.getValue();
            } else {
                return null;
            }
        } while (!yv5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return l0aVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, l0a l0aVar) {
        Object obj;
        l0aVar.getClass();
        fz9 fz9Var = (fz9) this.f;
        cz9 h = fz9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            cz9 cz9Var = new cz9(str, l0aVar);
            fz9Var.d++;
            cz9 cz9Var2 = fz9Var.b;
            if (cz9Var2 == null) {
                fz9Var.a = cz9Var;
                fz9Var.b = cz9Var;
            } else {
                cz9Var2.c = cz9Var;
                cz9Var.d = cz9Var2;
                fz9Var.b = cz9Var;
            }
            obj = null;
        }
        if (((l0a) obj) == null) {
            return;
        }
        zf6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            pc9 pc9Var = (pc9) this.b;
            if (pc9Var == null) {
                pc9Var = new pc9(this);
            }
            this.b = pc9Var;
            try {
                v66.class.getDeclaredConstructor(null);
                pc9 pc9Var2 = (pc9) this.b;
                if (pc9Var2 != null) {
                    pc9Var2.a.add(v66.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = v66.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        xob.c("Can not perform this action after onSaveInstanceState");
    }

    public bp() {
        this.f = new fz9();
        this.e = true;
    }
}
