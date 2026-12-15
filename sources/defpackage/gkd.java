package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class gkd extends Fragment implements w96 {
    public static final WeakHashMap b = new WeakHashMap();
    public final kn8 a = new kn8();

    @Override
    public final void a(String str, s96 s96Var) {
        this.a.a(str, s96Var);
    }

    @Override
    public final s96 b(Class cls, String str) {
        return (s96) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (s96 s96Var : ((Map) this.a.b).values()) {
            s96Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (s96 s96Var : ((Map) this.a.b).values()) {
            s96Var.onActivityResult(i, i2, intent);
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
        kn8 kn8Var = this.a;
        kn8Var.a = (byte) 5;
        for (s96 s96Var : ((Map) kn8Var.b).values()) {
            s96Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        kn8 kn8Var = this.a;
        kn8Var.a = (byte) 3;
        for (s96 s96Var : ((Map) kn8Var.b).values()) {
            s96Var.onResume();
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
        kn8 kn8Var = this.a;
        kn8Var.a = (byte) 2;
        for (s96 s96Var : ((Map) kn8Var.b).values()) {
            s96Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        kn8 kn8Var = this.a;
        kn8Var.a = (byte) 4;
        for (s96 s96Var : ((Map) kn8Var.b).values()) {
            s96Var.onStop();
        }
    }
}
