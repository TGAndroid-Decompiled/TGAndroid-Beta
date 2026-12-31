package defpackage;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
public final class df0 implements ls4 {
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
    public final os4 q;
    public boolean r;
    public int s;

    public df0(os4 os4Var) {
        os4Var.H();
        or4 or4Var = os4Var.w;
        if (or4Var != null) {
            or4Var.b.getClassLoader();
        }
        this.a = new ArrayList();
        this.o = false;
        this.s = -1;
        this.q = os4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (os4.K(2)) {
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

    public final void b(et4 et4Var) {
        this.a.add(et4Var);
        et4Var.d = this.b;
        et4Var.e = this.c;
        et4Var.f = this.d;
        et4Var.g = this.e;
    }

    public final void c(int i) {
        et4 et4Var;
        if (this.g) {
            if (os4.K(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                mr4 mr4Var = ((et4) arrayList.get(i2)).b;
                if (mr4Var != null) {
                    mr4Var.M += i;
                    if (os4.K(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + et4Var.b + " to " + et4Var.b.M);
                    }
                }
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            et4 et4Var = (et4) arrayList.get(size);
            if (et4Var.c) {
                if (et4Var.a == 8) {
                    et4Var.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = et4Var.b.S;
                    et4Var.a = 2;
                    et4Var.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        et4 et4Var2 = (et4) arrayList.get(i2);
                        if (et4Var2.c && et4Var2.b.S == i) {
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
            if (os4.K(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new gi6());
                g("  ", printWriter, true);
                printWriter.close();
            }
            this.r = true;
            boolean z3 = this.g;
            os4 os4Var = this.q;
            if (z3) {
                this.s = os4Var.k.getAndIncrement();
            } else {
                this.s = -1;
            }
            if (z2) {
                os4Var.y(this, z);
            }
            return this.s;
        }
        une.b("commit already called");
        return 0;
    }

    public final void f(int i, mr4 mr4Var, String str) {
        String str2 = mr4Var.f0;
        if (str2 != null) {
            dt4.c(mr4Var, str2);
        }
        Class<?> cls = mr4Var.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str3 = mr4Var.T;
                if (str3 != null && !str.equals(str3)) {
                    StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                    sb.append(mr4Var);
                    sb.append(": was ");
                    une.b(zo6.q(mr4Var.T, " now ", str, sb));
                    return;
                }
                mr4Var.T = str;
            }
            if (i != 0) {
                if (i != -1) {
                    int i2 = mr4Var.R;
                    if (i2 != 0 && i2 != i) {
                        StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                        sb2.append(mr4Var);
                        int i3 = mr4Var.R;
                        sb2.append(": was ");
                        sb2.append(i3);
                        sb2.append(" now ");
                        sb2.append(i);
                        throw new IllegalStateException(sb2.toString());
                    }
                    mr4Var.R = i;
                    mr4Var.S = i;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + mr4Var + " with tag " + str + " to container view with no id");
                }
            }
            b(new et4(1, mr4Var));
            mr4Var.N = this.q;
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
                et4 et4Var = (et4) arrayList.get(i);
                switch (et4Var.a) {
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
                        str2 = "cmd=" + et4Var.a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(et4Var.b);
                if (z) {
                    if (et4Var.d != 0 || et4Var.e != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(et4Var.d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(et4Var.e));
                    }
                    if (et4Var.f != 0 || et4Var.g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(et4Var.f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(et4Var.g));
                    }
                }
            }
        }
    }

    public final void h(mr4 mr4Var) {
        os4 os4Var = mr4Var.N;
        if (os4Var != null && os4Var != this.q) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + mr4Var.toString() + " is already attached to a FragmentManager.");
        }
        b(new et4(3, mr4Var));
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
