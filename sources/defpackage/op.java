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
public final class op {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public op(TextView textView) {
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
        np npVar = (np) this.f;
        Drawable checkMarkDrawable = npVar.getCheckMarkDrawable();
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
                    mutate.setState(npVar.getDrawableState());
                }
                npVar.setCheckMarkDrawable(mutate);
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
        irb.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final o2a d() {
        Map.Entry entry;
        o2a o2aVar;
        Iterator it = ((i1a) this.f).iterator();
        do {
            e1a e1aVar = (e1a) it;
            if (e1aVar.hasNext()) {
                entry = (Map.Entry) e1aVar.next();
                entry.getClass();
                o2aVar = (o2a) entry.getValue();
            } else {
                return null;
            }
        } while (!by5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return o2aVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, o2a o2aVar) {
        Object obj;
        o2aVar.getClass();
        i1a i1aVar = (i1a) this.f;
        f1a h = i1aVar.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            f1a f1aVar = new f1a(str, o2aVar);
            i1aVar.d++;
            f1a f1aVar2 = i1aVar.b;
            if (f1aVar2 == null) {
                i1aVar.a = f1aVar;
                i1aVar.b = f1aVar;
            } else {
                f1aVar2.c = f1aVar;
                f1aVar.d = f1aVar2;
                i1aVar.b = f1aVar;
            }
            obj = null;
        }
        if (((o2a) obj) == null) {
            return;
        }
        ei6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            ve9 ve9Var = (ve9) this.b;
            if (ve9Var == null) {
                ve9Var = new ve9(this);
            }
            this.b = ve9Var;
            try {
                b96.class.getDeclaredConstructor(null);
                ve9 ve9Var2 = (ve9) this.b;
                if (ve9Var2 != null) {
                    ve9Var2.a.add(b96.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = b96.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        irb.b("Can not perform this action after onSaveInstanceState");
    }

    public op() {
        this.f = new i1a();
        this.e = true;
    }
}
