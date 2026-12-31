package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class hig extends Fragment implements u66 {
    public static final WeakHashMap b = new WeakHashMap();
    public final yj8 a = new yj8();

    @Override
    public final void a(String str, q66 q66Var) {
        this.a.a(str, q66Var);
    }

    @Override
    public final q66 b(Class cls, String str) {
        return (q66) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (q66 q66Var : ((Map) this.a.b).values()) {
            q66Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (q66 q66Var : ((Map) this.a.b).values()) {
            q66Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.b(bundle);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        yj8 yj8Var = this.a;
        yj8Var.a = (byte) 5;
        for (q66 q66Var : ((Map) yj8Var.b).values()) {
            q66Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        yj8 yj8Var = this.a;
        yj8Var.a = (byte) 3;
        for (q66 q66Var : ((Map) yj8Var.b).values()) {
            q66Var.onResume();
        }
    }

    @Override
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.c(bundle);
    }

    @Override
    public final void onStart() {
        super.onStart();
        yj8 yj8Var = this.a;
        yj8Var.a = (byte) 2;
        for (q66 q66Var : ((Map) yj8Var.b).values()) {
            q66Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        yj8 yj8Var = this.a;
        yj8Var.a = (byte) 4;
        for (q66 q66Var : ((Map) yj8Var.b).values()) {
            q66Var.onStop();
        }
    }
}
