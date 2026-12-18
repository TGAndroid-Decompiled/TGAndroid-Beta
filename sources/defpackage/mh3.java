package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
public final class mh3 {
    public final ViewGroup a;
    public final ArrayList b;
    public final ArrayList c;
    public boolean d;
    public boolean e;

    public mh3(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.a = viewGroup;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public final void a(ArrayList arrayList, boolean z) {
        if (dy4.K(2)) {
            Log.v("FragmentManager", "Collecting Effects");
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            if (!listIterator.hasPrevious()) {
                if (dy4.K(2)) {
                    Log.v("FragmentManager", "Executing operations from null to null");
                }
                if (!arrayList.isEmpty()) {
                    e6b e6bVar = (e6b) y40.g(1, arrayList);
                    throw null;
                }
                throw new NoSuchElementException("List is empty.");
            }
            e6b e6bVar2 = (e6b) listIterator.previous();
            throw null;
        }
        e6b e6bVar3 = (e6b) it.next();
        throw null;
    }

    public final void b() {
        if (!this.a.isAttachedToWindow()) {
            c();
            this.e = false;
            return;
        }
        synchronized (this.b) {
            ArrayList arrayList = new ArrayList(this.c);
            this.c.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e6b e6bVar = (e6b) obj;
                if (this.b.isEmpty()) {
                    e6bVar.getClass();
                } else {
                    throw null;
                }
            }
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                e6b e6bVar2 = (e6b) obj2;
                if (this.d) {
                    if (dy4.K(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + e6bVar2);
                    }
                    e6bVar2.b();
                    throw null;
                }
                if (dy4.K(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + e6bVar2);
                }
                e6bVar2.a(this.a);
                this.d = false;
                this.c.add(e6bVar2);
            }
            if (!this.b.isEmpty()) {
                e();
                ArrayList arrayList2 = new ArrayList(this.b);
                if (arrayList2.isEmpty()) {
                    return;
                }
                this.b.clear();
                this.c.addAll(arrayList2);
                if (dy4.K(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                }
                a(arrayList2, this.e);
                throw null;
            }
        }
    }

    public final void c() {
        String str;
        String str2;
        if (dy4.K(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean isAttachedToWindow = this.a.isAttachedToWindow();
        synchronized (this.b) {
            e();
            d(this.b);
            ArrayList arrayList = new ArrayList(this.c);
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((e6b) obj).getClass();
            }
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                e6b e6bVar = (e6b) obj2;
                if (dy4.K(2)) {
                    if (isAttachedToWindow) {
                        str2 = "";
                    } else {
                        str2 = "Container " + this.a + " is not attached to window. ";
                    }
                    Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + e6bVar);
                }
                e6bVar.a(this.a);
            }
            ArrayList arrayList2 = new ArrayList(this.b);
            int size3 = arrayList2.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList2.get(i4);
                i4++;
                ((e6b) obj3).getClass();
            }
            int size4 = arrayList2.size();
            while (i < size4) {
                Object obj4 = arrayList2.get(i);
                i++;
                e6b e6bVar2 = (e6b) obj4;
                if (dy4.K(2)) {
                    if (isAttachedToWindow) {
                        str = "";
                    } else {
                        str = "Container " + this.a + " is not attached to window. ";
                    }
                    Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + e6bVar2);
                }
                e6bVar2.a(this.a);
            }
        }
    }

    public final void d(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((e6b) obj).getClass();
                np2.d(null, arrayList2);
            }
            List k = hp2.k(hp2.m(arrayList2));
            int size2 = k.size();
            for (int i2 = 0; i2 < size2; i2++) {
                d6b d6bVar = (d6b) k.get(i2);
                d6bVar.getClass();
                ViewGroup viewGroup = this.a;
                viewGroup.getClass();
                if (!d6bVar.a) {
                    d6bVar.c(viewGroup);
                }
                d6bVar.a = true;
            }
            return;
        }
        e6b e6bVar = (e6b) arrayList.get(0);
        throw null;
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((e6b) obj).getClass();
        }
    }
}
