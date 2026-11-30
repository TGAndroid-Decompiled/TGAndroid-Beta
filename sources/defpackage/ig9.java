package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.SparseArray;
import java.util.WeakHashMap;
public abstract class ig9 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static void a(hg9 hg9Var, int i, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (c) {
            WeakHashMap weakHashMap = b;
            SparseArray sparseArray = (SparseArray) weakHashMap.get(hg9Var);
            if (sparseArray == null) {
                sparseArray = new SparseArray();
                weakHashMap.put(hg9Var, sparseArray);
            }
            sparseArray.append(i, new gg9(colorStateList, hg9Var.a.getConfiguration(), theme));
        }
    }
}
