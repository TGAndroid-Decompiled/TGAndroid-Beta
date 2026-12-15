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
        prb.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final r2a d() {
        Map.Entry entry;
        r2a r2aVar;
        Iterator it = ((l1a) this.f).iterator();
        do {
            h1a h1aVar = (h1a) it;
            if (h1aVar.hasNext()) {
                entry = (Map.Entry) h1aVar.next();
                entry.getClass();
                r2aVar = (r2a) entry.getValue();
            } else {
                return null;
            }
        } while (!dy5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return r2aVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, r2a r2aVar) {
        Object obj;
        r2aVar.getClass();
        l1a l1aVar = (l1a) this.f;
        i1a h = l1aVar.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            i1a i1aVar = new i1a(str, r2aVar);
            l1aVar.d++;
            i1a i1aVar2 = l1aVar.b;
            if (i1aVar2 == null) {
                l1aVar.a = i1aVar;
                l1aVar.b = i1aVar;
            } else {
                i1aVar2.c = i1aVar;
                i1aVar.d = i1aVar2;
                l1aVar.b = i1aVar;
            }
            obj = null;
        }
        if (((r2a) obj) == null) {
            return;
        }
        gi6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            ye9 ye9Var = (ye9) this.b;
            if (ye9Var == null) {
                ye9Var = new ye9(this);
            }
            this.b = ye9Var;
            try {
                d96.class.getDeclaredConstructor(null);
                ye9 ye9Var2 = (ye9) this.b;
                if (ye9Var2 != null) {
                    ye9Var2.a.add(d96.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = d96.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        prb.b("Can not perform this action after onSaveInstanceState");
    }

    public op() {
        this.f = new l1a();
        this.e = true;
    }
}
