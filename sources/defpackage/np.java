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
        bqb.d("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final r1a d() {
        Map.Entry entry;
        r1a r1aVar;
        Iterator it = ((l0a) this.f).iterator();
        do {
            h0a h0aVar = (h0a) it;
            if (h0aVar.hasNext()) {
                entry = (Map.Entry) h0aVar.next();
                entry.getClass();
                r1aVar = (r1a) entry.getValue();
            } else {
                return null;
            }
        } while (!hx5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return r1aVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, r1a r1aVar) {
        Object obj;
        r1aVar.getClass();
        l0a l0aVar = (l0a) this.f;
        i0a h = l0aVar.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            i0a i0aVar = new i0a(str, r1aVar);
            l0aVar.d++;
            i0a i0aVar2 = l0aVar.b;
            if (i0aVar2 == null) {
                l0aVar.a = i0aVar;
                l0aVar.b = i0aVar;
            } else {
                i0aVar2.c = i0aVar;
                i0aVar.d = i0aVar2;
                l0aVar.b = i0aVar;
            }
            obj = null;
        }
        if (((r1a) obj) == null) {
            return;
        }
        jh6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            ce9 ce9Var = (ce9) this.b;
            if (ce9Var == null) {
                ce9Var = new ce9(this);
            }
            this.b = ce9Var;
            try {
                h86.class.getDeclaredConstructor(null);
                ce9 ce9Var2 = (ce9) this.b;
                if (ce9Var2 != null) {
                    ce9Var2.a.add(h86.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = h86.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        bqb.d("Can not perform this action after onSaveInstanceState");
    }

    public np() {
        this.f = new l0a();
        this.e = true;
    }
}
