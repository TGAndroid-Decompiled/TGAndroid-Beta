package defpackage;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
public final class ud0 implements fs4 {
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
    public final is4 q;
    public boolean r;
    public int s;

    public ud0(is4 is4Var) {
        is4Var.H();
        hr4 hr4Var = is4Var.w;
        if (hr4Var != null) {
            hr4Var.b.getClassLoader();
        }
        this.a = new ArrayList();
        this.o = false;
        this.s = -1;
        this.q = is4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (is4.K(2)) {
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

    public final void b(ys4 ys4Var) {
        this.a.add(ys4Var);
        ys4Var.d = this.b;
        ys4Var.e = this.c;
        ys4Var.f = this.d;
        ys4Var.g = this.e;
    }

    public final void c(int i) {
        ys4 ys4Var;
        if (this.g) {
            if (is4.K(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                fr4 fr4Var = ((ys4) arrayList.get(i2)).b;
                if (fr4Var != null) {
                    fr4Var.J += i;
                    if (is4.K(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + ys4Var.b + " to " + ys4Var.b.J);
                    }
                }
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            ys4 ys4Var = (ys4) arrayList.get(size);
            if (ys4Var.c) {
                if (ys4Var.a == 8) {
                    ys4Var.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = ys4Var.b.P;
                    ys4Var.a = 2;
                    ys4Var.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        ys4 ys4Var2 = (ys4) arrayList.get(i2);
                        if (ys4Var2.c && ys4Var2.b.P == i) {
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
            if (is4.K(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new mh6());
                g("  ", printWriter, true);
                printWriter.close();
            }
            this.r = true;
            boolean z3 = this.g;
            is4 is4Var = this.q;
            if (z3) {
                this.s = is4Var.k.getAndIncrement();
            } else {
                this.s = -1;
            }
            if (z2) {
                is4Var.y(this, z);
            }
            return this.s;
        }
        rmb.g("commit already called");
        return 0;
    }

    public final void f(int i, fr4 fr4Var, String str) {
        String str2 = fr4Var.c0;
        if (str2 != null) {
            xs4.c(fr4Var, str2);
        }
        Class<?> cls = fr4Var.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str3 = fr4Var.Q;
                if (str3 != null && !str.equals(str3)) {
                    StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                    sb.append(fr4Var);
                    sb.append(": was ");
                    rmb.g(rw6.p(fr4Var.Q, " now ", str, sb));
                    return;
                }
                fr4Var.Q = str;
            }
            if (i != 0) {
                if (i != -1) {
                    int i2 = fr4Var.O;
                    if (i2 != 0 && i2 != i) {
                        StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                        sb2.append(fr4Var);
                        int i3 = fr4Var.O;
                        sb2.append(": was ");
                        sb2.append(i3);
                        sb2.append(" now ");
                        sb2.append(i);
                        throw new IllegalStateException(sb2.toString());
                    }
                    fr4Var.O = i;
                    fr4Var.P = i;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + fr4Var + " with tag " + str + " to container view with no id");
                }
            }
            b(new ys4(1, fr4Var));
            fr4Var.K = this.q;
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
                ys4 ys4Var = (ys4) arrayList.get(i);
                switch (ys4Var.a) {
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
                        str2 = "cmd=" + ys4Var.a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(ys4Var.b);
                if (z) {
                    if (ys4Var.d != 0 || ys4Var.e != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(ys4Var.d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(ys4Var.e));
                    }
                    if (ys4Var.f != 0 || ys4Var.g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(ys4Var.f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(ys4Var.g));
                    }
                }
            }
        }
    }

    public final void h(fr4 fr4Var) {
        is4 is4Var = fr4Var.K;
        if (is4Var != null && is4Var != this.q) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fr4Var.toString() + " is already attached to a FragmentManager.");
        }
        b(new ys4(3, fr4Var));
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
