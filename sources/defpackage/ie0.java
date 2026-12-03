package defpackage;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
public final class ie0 implements at4 {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String h;
    public int i;
    public CharSequence j;
    public int k;
    public CharSequence l;
    public ArrayList m;
    public ArrayList n;
    public boolean o;
    public ArrayList p;
    public final dt4 q;
    public boolean r;
    public int s;

    public ie0(dt4 dt4Var) {
        dt4Var.H();
        cs4 cs4Var = dt4Var.w;
        if (cs4Var != null) {
            cs4Var.b.getClassLoader();
        }
        this.a = new ArrayList();
        this.o = false;
        this.s = -1;
        this.q = dt4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (dt4.K(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.g) {
            this.q.d.add(this);
            return true;
        }
        return true;
    }

    public final void b(tt4 tt4Var) {
        this.a.add(tt4Var);
        tt4Var.d = this.b;
        tt4Var.e = this.c;
        tt4Var.f = this.d;
        tt4Var.g = this.e;
    }

    public final void c(int i) {
        tt4 tt4Var;
        if (this.g) {
            if (dt4.K(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                as4 as4Var = ((tt4) arrayList.get(i2)).b;
                if (as4Var != null) {
                    as4Var.J += i;
                    if (dt4.K(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + tt4Var.b + " to " + tt4Var.b.J);
                    }
                }
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            tt4 tt4Var = (tt4) arrayList.get(size);
            if (tt4Var.c) {
                if (tt4Var.a == 8) {
                    tt4Var.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = tt4Var.b.P;
                    tt4Var.a = 2;
                    tt4Var.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        tt4 tt4Var2 = (tt4) arrayList.get(i2);
                        if (tt4Var2.c && tt4Var2.b.P == i) {
                            arrayList.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final int e(boolean z, boolean z2) {
        if (!this.r) {
            if (dt4.K(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new ii6());
                g("  ", printWriter, true);
                printWriter.close();
            }
            this.r = true;
            boolean z3 = this.g;
            dt4 dt4Var = this.q;
            if (z3) {
                this.s = dt4Var.k.getAndIncrement();
            } else {
                this.s = -1;
            }
            if (z2) {
                dt4Var.y(this, z);
            }
            return this.s;
        }
        knb.g("commit already called");
        return 0;
    }

    public final void f(int i, as4 as4Var, String str) {
        String str2 = as4Var.c0;
        if (str2 != null) {
            st4.c(as4Var, str2);
        }
        Class<?> cls = as4Var.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str3 = as4Var.Q;
                if (str3 != null && !str.equals(str3)) {
                    StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                    sb.append(as4Var);
                    sb.append(": was ");
                    knb.g(x07.o(as4Var.Q, " now ", str, sb));
                    return;
                }
                as4Var.Q = str;
            }
            if (i != 0) {
                if (i != -1) {
                    int i2 = as4Var.O;
                    if (i2 != 0 && i2 != i) {
                        StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                        sb2.append(as4Var);
                        int i3 = as4Var.O;
                        sb2.append(": was ");
                        sb2.append(i3);
                        sb2.append(" now ");
                        sb2.append(i);
                        throw new IllegalStateException(sb2.toString());
                    }
                    as4Var.O = i;
                    as4Var.P = i;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + as4Var + " with tag " + str + " to container view with no id");
                }
            }
            b(new tt4(1, as4Var));
            as4Var.K = this.q;
            return;
        }
        String canonicalName = cls.getCanonicalName();
        throw new IllegalStateException("Fragment " + canonicalName + " must be a public static class to be  properly recreated from instance state.");
    }

    public final void g(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.h);
            printWriter.print(" mIndex=");
            printWriter.print(this.s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.r);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.l);
            }
        }
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                tt4 tt4Var = (tt4) arrayList.get(i);
                switch (tt4Var.a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + tt4Var.a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(tt4Var.b);
                if (z) {
                    if (tt4Var.d != 0 || tt4Var.e != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(tt4Var.d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(tt4Var.e));
                    }
                    if (tt4Var.f != 0 || tt4Var.g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(tt4Var.f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(tt4Var.g));
                    }
                }
            }
        }
    }

    public final void h(as4 as4Var) {
        dt4 dt4Var = as4Var.K;
        if (dt4Var != null && dt4Var != this.q) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + as4Var.toString() + " is already attached to a FragmentManager.");
        }
        b(new tt4(3, as4Var));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.s >= 0) {
            sb.append(" #");
            sb.append(this.s);
        }
        if (this.h != null) {
            sb.append(" ");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }
}
