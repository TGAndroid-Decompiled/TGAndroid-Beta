package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class vfd extends Fragment implements c76 {
    public static final WeakHashMap b = new WeakHashMap();
    public final uj8 a = new uj8();

    @Override
    public final void a(String str, y66 y66Var) {
        this.a.a(str, y66Var);
    }

    @Override
    public final y66 b(Class cls, String str) {
        return (y66) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (y66 y66Var : ((Map) this.a.b).values()) {
            y66Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (y66 y66Var : ((Map) this.a.b).values()) {
            y66Var.onActivityResult(i, i2, intent);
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
        uj8 uj8Var = this.a;
        uj8Var.a = (byte) 5;
        for (y66 y66Var : ((Map) uj8Var.b).values()) {
            y66Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        uj8 uj8Var = this.a;
        uj8Var.a = (byte) 3;
        for (y66 y66Var : ((Map) uj8Var.b).values()) {
            y66Var.onResume();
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
        uj8 uj8Var = this.a;
        uj8Var.a = (byte) 2;
        for (y66 y66Var : ((Map) uj8Var.b).values()) {
            y66Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        uj8 uj8Var = this.a;
        uj8Var.a = (byte) 4;
        for (y66 y66Var : ((Map) uj8Var.b).values()) {
            y66Var.onStop();
        }
    }
}
