package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class ved extends Fragment implements j66 {
    public static final WeakHashMap b = new WeakHashMap();
    public final dj8 a = new dj8();

    @Override
    public final void a(String str, f66 f66Var) {
        this.a.a(str, f66Var);
    }

    @Override
    public final f66 b(Class cls, String str) {
        return (f66) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (f66 f66Var : ((Map) this.a.b).values()) {
            f66Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (f66 f66Var : ((Map) this.a.b).values()) {
            f66Var.onActivityResult(i, i2, intent);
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
        dj8 dj8Var = this.a;
        dj8Var.a = (byte) 5;
        for (f66 f66Var : ((Map) dj8Var.b).values()) {
            f66Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        dj8 dj8Var = this.a;
        dj8Var.a = (byte) 3;
        for (f66 f66Var : ((Map) dj8Var.b).values()) {
            f66Var.onResume();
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
        dj8 dj8Var = this.a;
        dj8Var.a = (byte) 2;
        for (f66 f66Var : ((Map) dj8Var.b).values()) {
            f66Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        dj8 dj8Var = this.a;
        dj8Var.a = (byte) 4;
        for (f66 f66Var : ((Map) dj8Var.b).values()) {
            f66Var.onStop();
        }
    }
}
