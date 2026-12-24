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
        cub.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final o4a d() {
        Map.Entry entry;
        o4a o4aVar;
        Iterator it = ((h3a) this.f).iterator();
        do {
            d3a d3aVar = (d3a) it;
            if (d3aVar.hasNext()) {
                entry = (Map.Entry) d3aVar.next();
                entry.getClass();
                o4aVar = (o4a) entry.getValue();
            } else {
                return null;
            }
        } while (!ry5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return o4aVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, o4a o4aVar) {
        Object obj;
        o4aVar.getClass();
        h3a h3aVar = (h3a) this.f;
        e3a c = h3aVar.c(str);
        if (c != null) {
            obj = c.b;
        } else {
            e3a e3aVar = new e3a(str, o4aVar);
            h3aVar.d++;
            e3a e3aVar2 = h3aVar.b;
            if (e3aVar2 == null) {
                h3aVar.a = e3aVar;
                h3aVar.b = e3aVar;
            } else {
                e3aVar2.c = e3aVar;
                e3aVar.d = e3aVar2;
                h3aVar.b = e3aVar;
            }
            obj = null;
        }
        if (((o4a) obj) == null) {
            return;
        }
        vi6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            wg9 wg9Var = (wg9) this.b;
            if (wg9Var == null) {
                wg9Var = new wg9(this);
            }
            this.b = wg9Var;
            try {
                s96.class.getDeclaredConstructor(null);
                wg9 wg9Var2 = (wg9) this.b;
                if (wg9Var2 != null) {
                    wg9Var2.a.add(s96.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = s96.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        cub.b("Can not perform this action after onSaveInstanceState");
    }

    public op() {
        this.f = new h3a();
        this.e = true;
    }
}
