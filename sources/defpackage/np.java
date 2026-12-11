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
public final class np {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public np(TextView textView) {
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
        mp mpVar = (mp) this.f;
        Drawable checkMarkDrawable = mpVar.getCheckMarkDrawable();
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
                    mutate.setState(mpVar.getDrawableState());
                }
                mpVar.setCheckMarkDrawable(mutate);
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
        xpb.d("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final i1a d() {
        Map.Entry entry;
        i1a i1aVar;
        Iterator it = ((c0a) this.f).iterator();
        do {
            yz9 yz9Var = (yz9) it;
            if (yz9Var.hasNext()) {
                entry = (Map.Entry) yz9Var.next();
                entry.getClass();
                i1aVar = (i1a) entry.getValue();
            } else {
                return null;
            }
        } while (!fx5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return i1aVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, i1a i1aVar) {
        Object obj;
        i1aVar.getClass();
        c0a c0aVar = (c0a) this.f;
        zz9 h = c0aVar.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            zz9 zz9Var = new zz9(str, i1aVar);
            c0aVar.d++;
            zz9 zz9Var2 = c0aVar.b;
            if (zz9Var2 == null) {
                c0aVar.a = zz9Var;
                c0aVar.b = zz9Var;
            } else {
                zz9Var2.c = zz9Var;
                zz9Var.d = zz9Var2;
                c0aVar.b = zz9Var;
            }
            obj = null;
        }
        if (((i1a) obj) == null) {
            return;
        }
        ih6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            td9 td9Var = (td9) this.b;
            if (td9Var == null) {
                td9Var = new td9(this);
            }
            this.b = td9Var;
            try {
                f86.class.getDeclaredConstructor(null);
                td9 td9Var2 = (td9) this.b;
                if (td9Var2 != null) {
                    td9Var2.a.add(f86.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = f86.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        xpb.d("Can not perform this action after onSaveInstanceState");
    }

    public np() {
        this.f = new c0a();
        this.e = true;
    }
}
