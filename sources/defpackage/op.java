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
        vrb.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final u2a d() {
        Map.Entry entry;
        u2a u2aVar;
        Iterator it = ((o1a) this.f).iterator();
        do {
            k1a k1aVar = (k1a) it;
            if (k1aVar.hasNext()) {
                entry = (Map.Entry) k1aVar.next();
                entry.getClass();
                u2aVar = (u2a) entry.getValue();
            } else {
                return null;
            }
        } while (!gy5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return u2aVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, u2a u2aVar) {
        Object obj;
        u2aVar.getClass();
        o1a o1aVar = (o1a) this.f;
        l1a h = o1aVar.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            l1a l1aVar = new l1a(str, u2aVar);
            o1aVar.d++;
            l1a l1aVar2 = o1aVar.b;
            if (l1aVar2 == null) {
                o1aVar.a = l1aVar;
                o1aVar.b = l1aVar;
            } else {
                l1aVar2.c = l1aVar;
                l1aVar.d = l1aVar2;
                o1aVar.b = l1aVar;
            }
            obj = null;
        }
        if (((u2a) obj) == null) {
            return;
        }
        ji6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            bf9 bf9Var = (bf9) this.b;
            if (bf9Var == null) {
                bf9Var = new bf9(this);
            }
            this.b = bf9Var;
            try {
                g96.class.getDeclaredConstructor(null);
                bf9 bf9Var2 = (bf9) this.b;
                if (bf9Var2 != null) {
                    bf9Var2.a.add(g96.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = g96.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        vrb.b("Can not perform this action after onSaveInstanceState");
    }

    public op() {
        this.f = new o1a();
        this.e = true;
    }
}
